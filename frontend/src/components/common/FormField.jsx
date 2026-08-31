import './FormField.css';

const FormField = ({
  label, name, type = 'text', value, onChange, error, placeholder, required,
  options, disabled, rows, hint, className = '',
}) => {
  const id = `field-${name}`;
  return (
    <div className={`form-field ${error ? 'has-error' : ''} ${className}`}>
      {label && (
        <label htmlFor={id}>
          {label}{required && <span className="required">*</span>}
        </label>
      )}
      {type === 'select' ? (
        <select id={id} name={name} value={value ?? ''} onChange={onChange} disabled={disabled}>
          <option value="">{placeholder || 'Select...'}</option>
          {(options || []).map((opt) => (
            <option key={opt.value ?? opt} value={opt.value ?? opt}>{opt.label ?? opt}</option>
          ))}
        </select>
      ) : type === 'textarea' ? (
        <textarea id={id} name={name} value={value ?? ''} onChange={onChange} placeholder={placeholder} disabled={disabled} rows={rows || 3} />
      ) : (
        <input id={id} name={name} type={type} value={value ?? ''} onChange={onChange} placeholder={placeholder} disabled={disabled} required={required} />
      )}
      {hint && !error && <span className="field-hint">{hint}</span>}
      {error && <span className="field-error">{error}</span>}
    </div>
  );
};

export default FormField;
