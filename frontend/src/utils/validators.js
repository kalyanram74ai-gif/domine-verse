
export function required(value, label = 'Field') {
  if (value == null || String(value).trim() === '') return label + ' is required';
  return null;
}

export function email(value) {
  if (!value) return null;
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value)) return 'Invalid email address';
  return null;
}

export function minLength(value, min, label = 'Field') {
  if (value && String(value).length < min) return label + ' must be at least ' + min + ' characters';
  return null;
}

export function maxLength(value, max, label = 'Field') {
  if (value && String(value).length > max) return label + ' must be at most ' + max + ' characters';
  return null;
}

export function positiveNumber(value, label = 'Value') {
  if (value == null || value === '') return null;
  if (isNaN(value) || Number(value) <= 0) return label + ' must be a positive number';
  return null;
}

export function phone(value) {
  if (!value) return null;
  if (!/^[+]?[0-9\s-]{7,15}$/.test(value)) return 'Invalid phone number';
  return null;
}

export function validateForm(fields, rules) {
  const errors = {};
  for (const [name, ruleList] of Object.entries(rules)) {
    for (const rule of ruleList) {
      const err = rule(fields[name]);
      if (err) { errors[name] = err; break; }
    }
  }
  return errors;
}

export function isEmpty(errors) {
  return Object.keys(errors).length === 0;
}
