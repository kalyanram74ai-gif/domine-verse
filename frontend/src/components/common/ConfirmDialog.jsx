import Modal from './Modal';
import './ConfirmDialog.css';

const ConfirmDialog = ({ isOpen, onClose, onConfirm, title = 'Confirm', message, confirmLabel = 'Confirm', cancelLabel = 'Cancel', danger = false, loading = false }) => (
  <Modal
    isOpen={isOpen}
    onClose={onClose}
    title={title}
    size="sm"
    footer={
      <>
        <button className="btn-cancel" onClick={onClose} disabled={loading}>{cancelLabel}</button>
        <button className={danger ? 'btn-danger' : 'btn-confirm'} onClick={onConfirm} disabled={loading}>
          {loading ? 'Please wait...' : confirmLabel}
        </button>
      </>
    }
  >
    <p className="confirm-message">{message}</p>
  </Modal>
);

export default ConfirmDialog;
