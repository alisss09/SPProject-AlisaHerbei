// ---------- small helpers ----------

async function readError(response) {
    try {
        const data = await response.json();
        return new Error(data.error || response.statusText);
    } catch (e) {
        return new Error(response.statusText);
    }
}

const api = {
    async get(url) {
        const response = await fetch(url);
        if (!response.ok) throw await readError(response);
        return response.json();
    },
    async post(url, body) {
        const response = await fetch(url, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(body)
        });
        if (!response.ok) throw await readError(response);
        return response.json();
    }
};

// creates an HTML element: el('li', {class: 'x', onclick: f}, 'text', otherElement)
function el(tag, props = {}, ...children) {
    const element = document.createElement(tag);
    for (const [key, value] of Object.entries(props)) {
        if (key === 'class') element.className = value;
        else if (key.startsWith('on')) element.addEventListener(key.substring(2), value);
        else element.setAttribute(key, value);
    }
    for (const child of children) {
        if (child !== null && child !== undefined && child !== '') element.append(child);
    }
    return element;
}

// reads all the filled-in inputs of a form into an object (numbers become numbers)
function formToObject(form) {
    const data = {};
    for (const input of form.querySelectorAll('input, select')) {
        if (input.value === '') continue;
        data[input.name] = input.type === 'number' ? parseFloat(input.value) : input.value;
    }
    return data;
}

// ---------- state ----------

let currentCollectionId = null;

const DETAIL_FIELDS = {
    note: [{name: 'text', label: 'Note'}],
    sketch: [{name: 'url', label: 'Image link or file name'}],
    fabric: [{name: 'material', label: 'Material'}, {name: 'meters', label: 'Meters', type: 'number'}],
    cost: [{name: 'amount', label: 'Cost ($)', type: 'number'}],
    time: [{name: 'hours', label: 'Hours', type: 'number'}]
};

// ---------- collections list ----------

async function loadCollections() {
    const list = document.getElementById('collection-list');
    const collections = await api.get('/collections');

    if (collections.length === 0) {
        list.replaceChildren(el('li', {class: 'muted'}, 'No collections yet'));
        return;
    }

    list.replaceChildren(...collections.map(c =>
        el('li', {
                class: c.id === currentCollectionId ? 'active' : '',
                onclick: () => showCollection(c.id)
            },
            c.name,
            el('span', {}, [c.season, c.designer].filter(Boolean).join(' · '))
        )
    ));
}

// ---------- tree view ----------

async function showCollection(id) {
    currentCollectionId = id;
    const tree = document.getElementById('tree');

    try {
        const [collection, summary] = await Promise.all([
            api.get('/collections/' + id),
            api.get('/collections/' + id + '/summary')
        ]);
        tree.replaceChildren(
            el('h2', {}, collection.name),
            el('p', {class: 'muted'}, [collection.season, collection.designer].filter(Boolean).join(' · ')),
            addButton('+ Look', makeForm(
                [{name: 'name', label: 'Look name', required: true}, {name: 'theme', label: 'Theme'}],
                '/collections/' + collection.id + '/looks')),
            el('ul', {class: 'tree'}, ...collection.children.map(renderNode)),
            renderSummary(summary)
        );
    } catch (e) {
        tree.replaceChildren(el('p', {class: 'error'}, e.message));
    }
    loadCollections();
}

function renderNode(node) {
    switch (node.type) {
        case 'look':
            return el('li', {class: 'node-look'},
                el('span', {class: 'label'}, el('span', {class: 'tag'}, 'look'), node.name),
                node.theme ? el('span', {class: 'muted'}, ' — ' + node.theme) : null,
                addButton('+ Garment', makeForm(
                    [{name: 'name', label: 'Garment name', required: true}, {name: 'category', label: 'Category'}],
                    '/looks/' + node.id + '/garments')),
                el('ul', {}, ...node.children.map(renderNode))
            );
        case 'garment':
            return el('li', {class: 'node-garment'},
                el('span', {class: 'label'}, el('span', {class: 'tag'}, 'garment'), node.name),
                node.category ? el('span', {class: 'muted'}, ' (' + node.category + ')') : null,
                addButton('+ Detail', makeDetailForm(node.id)),
                el('ul', {}, ...node.children.map(renderNode))
            );
        default:
            return el('li', {class: 'node-detail'}, el('span', {class: 'tag'}, node.type), ...describeDetail(node));
    }
}

function describeDetail(detail) {
    switch (detail.type) {
        case 'note':
            return [detail.text];
        case 'fabric':
            return [detail.material + ', ' + detail.meters + ' m'];
        case 'cost':
            return [detail.amount + ' $'];
        case 'time':
            return [detail.hours + ' h'];
        case 'sketch':
            // show the picture only if it is a real link, otherwise just the file name
            if (detail.url.startsWith('http')) {
                return [detail.url, el('img', {class: 'sketch', src: detail.url, alt: 'sketch'})];
            }
            return [detail.url];
        default:
            return [JSON.stringify(detail)];
    }
}

// ---------- summary ----------

function renderSummary(summary) {
    const stat = (value, label) => el('div', {class: 'stat'}, el('strong', {}, String(value)), el('span', {}, label));

    const materials = Object.entries(summary.fabricByMaterial);
    const fabricTable = materials.length === 0
        ? el('p', {class: 'muted'}, 'No fabric added yet.')
        : el('table', {},
            el('tr', {}, el('th', {}, 'Material'), el('th', {}, 'Meters')),
            ...materials.map(([material, meters]) => el('tr', {}, el('td', {}, material), el('td', {}, meters + ' m'))));

    const looksTable = summary.perLook.length === 0
        ? el('p', {class: 'muted'}, 'No looks added yet.')
        : el('table', {},
            el('tr', {}, el('th', {}, 'Look'), el('th', {}, 'Garments'), el('th', {}, 'Fabric'),
                el('th', {}, 'Cost'), el('th', {}, 'Sewing')),
            ...summary.perLook.map(look => el('tr', {},
                el('td', {}, look.name),
                el('td', {}, String(look.garments)),
                el('td', {}, look.fabricMeters + ' m'),
                el('td', {}, look.productionCost + ' $'),
                el('td', {}, look.sewingHours + ' h'))));

    return el('div', {class: 'summary'},
        el('h3', {}, 'Summary'),
        el('div', {class: 'stats'},
            stat(summary.looks, 'looks'),
            stat(summary.garments, 'garments'),
            stat(summary.fabricMeters + ' m', 'fabric'),
            stat(summary.productionCost + ' $', 'cost'),
            stat(summary.sewingHours + ' h', 'sewing time')
        ),
        el('div', {class: 'summary-tables'},
            el('div', {}, el('h4', {}, 'Fabric to buy'), fabricTable),
            el('div', {}, el('h4', {}, 'Per look'), looksTable)
        )
    );
}

// ---------- forms ----------

// a small button that shows / hides the form under it
function addButton(text, form) {
    const button = el('button', {class: 'small', type: 'button', onclick: () => form.classList.toggle('hidden')}, text);
    return el('span', {}, button, form);
}

function makeInputs(fields) {
    return fields.map(f => {
        const input = el('input', {name: f.name, placeholder: f.label, type: f.type || 'text'});
        if (f.type === 'number') input.setAttribute('step', 'any');
        if (f.required) input.required = true;
        return input;
    });
}

function makeForm(fields, url) {
    const error = el('p', {class: 'error'});
    const form = el('form', {class: 'inline-form hidden'},
        ...makeInputs(fields),
        el('button', {type: 'submit'}, 'Add'),
        error
    );
    form.addEventListener('submit', e => submitForm(e, form, url, error));
    return form;
}

function makeDetailForm(garmentId) {
    const error = el('p', {class: 'error'});
    const fields = el('div', {class: 'fields'});
    const select = el('select', {name: 'type'},
        ...Object.keys(DETAIL_FIELDS).map(type => el('option', {value: type}, type)));

    const updateFields = () => fields.replaceChildren(...makeInputs(DETAIL_FIELDS[select.value]));
    select.addEventListener('change', updateFields);
    updateFields();

    const form = el('form', {class: 'inline-form hidden'}, select, fields, el('button', {type: 'submit'}, 'Add'), error);
    form.addEventListener('submit', e => submitForm(e, form, '/garments/' + garmentId + '/details', error));
    return form;
}

async function submitForm(event, form, url, errorElement) {
    event.preventDefault();
    errorElement.textContent = '';
    try {
        await api.post(url, formToObject(form));
        await showCollection(currentCollectionId);
    } catch (e) {
        errorElement.textContent = e.message;
    }
}

// ---------- new collection form ----------

const newCollectionForm = document.getElementById('new-collection-form');
newCollectionForm.addEventListener('submit', async event => {
    event.preventDefault();
    const error = newCollectionForm.querySelector('.error');
    error.textContent = '';
    try {
        const collection = await api.post('/collections', formToObject(newCollectionForm));
        newCollectionForm.reset();
        await showCollection(collection.id);
    } catch (e) {
        error.textContent = e.message;
    }
});

loadCollections();
