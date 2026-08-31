import { useState } from 'react';
import PageHeader from '../../components/common/PageHeader';
import FormField from '../../components/common/FormField';
import './FormPages.css';

const EmbeddedDeviceFormPage = () => {
  const [form, setForm] = useState({
    primaryIdentifier: '', description: '', category: '', status: 'ACTIVE',
    amount: '', notes: '', email: '', phone: '', type: '', location: '',
  });
  const [errors, setErrors] = useState({});
  const [submitting, setSubmitting] = useState(false);
  const [success, setSuccess] = useState(false);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
    setErrors({ ...errors, [e.target.name]: null });
  };

  const validate = () => {
    const e = {};
    if (!form.primaryIdentifier.trim()) e.primaryIdentifier = 'Required';
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleSubmit = async (ev) => {
    ev.preventDefault();
    if (!validate()) return;
    setSubmitting(true);
    try {
      await new Promise((r) => setTimeout(r, 300));
      setSuccess(true);
    } catch (err) {
      setErrors({ form: err.message });
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="form-page">
      <PageHeader title="Create EmbeddedDevice" subtitle="Add a new embeddeddevice record" />
      {success && <div className="form-success">Created successfully</div>}
      {errors.form && <div className="form-error">{errors.form}</div>}
      <form className="form-card" onSubmit={handleSubmit}>
        <div className="form-grid">
          <FormField label="Identifier" name="primaryIdentifier" value={form.primaryIdentifier} onChange={handleChange} error={errors.primaryIdentifier} required />
          <FormField label="Category" name="category" value={form.category} onChange={handleChange} />
          <FormField label="Status" name="status" type="select" value={form.status} onChange={handleChange} options={['ACTIVE','INACTIVE','PENDING']} />
          <FormField label="Type" name="type" value={form.type} onChange={handleChange} />
          <FormField label="Amount" name="amount" type="number" value={form.amount} onChange={handleChange} />
          <FormField label="Location" name="location" value={form.location} onChange={handleChange} />
          <FormField label="Email" name="email" type="email" value={form.email} onChange={handleChange} />
          <FormField label="Phone" name="phone" value={form.phone} onChange={handleChange} />
        </div>
        <FormField label="Description" name="description" type="textarea" value={form.description} onChange={handleChange} />
        <FormField label="Notes" name="notes" type="textarea" value={form.notes} onChange={handleChange} />
        <div className="form-actions">
          <button type="submit" className="btn-primary" disabled={submitting}>{submitting ? 'Saving...' : 'Create'}</button>
        </div>
      </form>
    </div>
  );
};
export default EmbeddedDeviceFormPage;
