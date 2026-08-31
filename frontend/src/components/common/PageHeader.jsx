import './PageHeader.css';

const PageHeader = ({ title, subtitle, actions }) => (
  <div className="page-header-v2">
    <div className="page-header-v2-text">
      <h1>{title}</h1>
      {subtitle && <p>{subtitle}</p>}
    </div>
    {actions && <div className="page-header-v2-actions">{actions}</div>}
  </div>
);

export default PageHeader;
