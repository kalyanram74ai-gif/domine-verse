import './LoadingSpinner.css';

const LoadingSpinner = ({ message = 'Loading...', fullPage = false }) => (
  <div className={fullPage ? 'spinner-fullpage' : 'spinner-inline'}>
    <div className="spinner" />
    {message && <p>{message}</p>}
  </div>
);

export default LoadingSpinner;
