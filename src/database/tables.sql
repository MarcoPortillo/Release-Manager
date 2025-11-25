CREATE TABLE services (
    service_name TEXT PRIMARY KEY,
    current_version INT NOT NULL
);

CREATE TABLE system_versions (
    id SERIAL PRIMARY KEY,
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE system_version_services (
    system_version_id INT REFERENCES system_versions(id),
    service_name TEXT,
    service_version INT,
    PRIMARY KEY (system_version_id, service_name)
);
