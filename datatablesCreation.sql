CREATE TABLE users (
    id bigint NOT NULL DEFAULT nextval('users_id_seq'::regclass),
    name VARCHAR(200),
    gender VARCHAR(20),
    dob DATE,
    mobile VARCHAR(20) UNIQUE,
    alternate_mobile VARCHAR(20),
    email TEXT UNIQUE,
    alternate_email TEXT,
    password TEXT,   -- store hashed password only (bcrypt)
    country_id BIGINT,
    state_id BIGINT,
    city_id BIGINT,
    country VARCHAR(100),
    address_1 TEXT,
    address_2 TEXT,
    role_id BIGINT,
    is_active BOOLEAN NOT NULL DEFAULT true,
    is_deleted BOOLEAN NOT NULL DEFAULT false,
    created_by VARCHAR(200),
    updated_by VARCHAR(200),
    created_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS master_role
(
     id BIGSERIAL PRIMARY KEY,
    role character varying(255) COLLATE pg_catalog."default" NOT NULL,
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    login_type character varying COLLATE pg_catalog."default",
    landing_page_url character varying(250) COLLATE pg_catalog."default",
    role_type_id integer,
    CONSTRAINT master_role_pkey PRIMARY KEY (id)
);

CREATE TABLE api_audit_log (
    id BIGSERIAL PRIMARY KEY,
    request_id VARCHAR(100),         -- unique request id (trace id)
    service_name VARCHAR(100),        -- which service handled it (gateway/master/order etc.)
    module_name VARCHAR(100),         -- module name like consultant/master/order/report
    user_id BIGINT,
    user_role_id VARCHAR(50),
    user_email VARCHAR(150),
    ip_address VARCHAR(50),
    http_method VARCHAR(10),
    endpoint TEXT,
    query_params TEXT,
    request_body TEXT,
    response_status INT,
    response_body TEXT,
    execution_time_ms BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE IF NOT EXISTS public.master_country
(
    id integer NOT NULL DEFAULT nextval('master_country_id_seq'::regclass),
    country_name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted boolean NOT NULL DEFAULT false,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    CONSTRAINT master_country_pkey PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.master_state
(
    id integer NOT NULL DEFAULT nextval('master_state_id_seq'::regclass),
    country_id integer NOT NULL,
    state_name character varying(255) COLLATE pg_catalog."default",
    state_code character varying(255) COLLATE pg_catalog."default",
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    state_lgd_code bigint,
    CONSTRAINT master_state_pkey PRIMARY KEY (id),
    CONSTRAINT fk_master_state_country_id FOREIGN KEY (country_id)
        REFERENCES public.master_country (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
)
	
	CREATE TABLE IF NOT EXISTS public.master_district
(
    id integer NOT NULL DEFAULT nextval('master_district_id_seq'::regclass),
    district_name character varying(255) COLLATE pg_catalog."default",
    district_code character varying(255) COLLATE pg_catalog."default",
    lgd_code bigint,
    state_id integer,
    division_id integer,
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    vpd_district_code character varying(255) COLLATE pg_catalog."default",
    CONSTRAINT master_district_pkey PRIMARY KEY (id),
    CONSTRAINT fk_master_district_division_id FOREIGN KEY (division_id)
        REFERENCES public.master_division (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_master_district_master_state FOREIGN KEY (state_id)
        REFERENCES public.master_state (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);
	
	
CREATE TABLE IF NOT EXISTS public.master_screen
(
    id BIGSERIAL PRIMARY KEY,
    screen_name character varying(100) COLLATE pg_catalog."default",
    path text COLLATE pg_catalog."default",
    is_active boolean DEFAULT true,
    module_id bigint,
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    label_icon character varying COLLATE pg_catalog."default",
    order_no integer
);

CREATE TABLE IF NOT EXISTS public.master_module
(
    id bigint NOT NULL DEFAULT nextval('master_module_id_seq'::regclass),
    domain_name character varying(100) COLLATE pg_catalog."default",
    module_name character varying(100) COLLATE pg_catalog."default",
    label_icon character varying(100) COLLATE pg_catalog."default",
    path text COLLATE pg_catalog."default",
    is_active boolean DEFAULT true,
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    is_header_required boolean,
    order_no integer,
    CONSTRAINT master_module_pkey PRIMARY KEY (id)
)


CREATE TABLE IF NOT EXISTS public.reports
(
    id bigint NOT NULL DEFAULT nextval('reports_id_seq'::regclass),
    incident_no bigint,
    file_path character varying(500) COLLATE pg_catalog."default",
    file_type_id bigint,
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT now(),
    created_by bigint NOT NULL,
    updated_on timestamp without time zone,
    updated_by bigint,
    direct_auth_status character varying(50) COLLATE pg_catalog."default",
    is_carecontext_added boolean,
    doc_ref_id character varying(100) COLLATE pg_catalog."default",
    CONSTRAINT reports_pkey PRIMARY KEY (id),
    CONSTRAINT fk_reports_created_by FOREIGN KEY (created_by)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_reports_file_type_id FOREIGN KEY (file_type_id)
        REFERENCES public.master_file_type (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_reports_updated_by FOREIGN KEY (updated_by)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);



CREATE TABLE IF NOT EXISTS public.master_notification_event
(
    id integer NOT NULL DEFAULT nextval('master_notification_event_id_seq'::regclass),
    event_name character varying(50) COLLATE pg_catalog."default",
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    CONSTRAINT pk_master_notification_event PRIMARY KEY (id),
    CONSTRAINT fk_master_notification_event_created_by FOREIGN KEY (created_by)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_master_notification_event_updated_by FOREIGN KEY (updated_by)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.notification_template
(
    id integer NOT NULL DEFAULT nextval('notification_template_id_seq'::regclass),
    notification_event_id integer NOT NULL,
    template_code character varying(50) COLLATE pg_catalog."default",
    template_message text COLLATE pg_catalog."default" NOT NULL,
    is_deleted boolean NOT NULL DEFAULT false,
    created_on timestamp without time zone NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by bigint,
    updated_on timestamp without time zone,
    updated_by bigint,
    CONSTRAINT pk_notification_template PRIMARY KEY (id),
    CONSTRAINT fk_notification_template_created_by FOREIGN KEY (created_by)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_notification_template_notification_event_id FOREIGN KEY (notification_event_id)
        REFERENCES public.master_notification_event (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk_notification_template_updated_by FOREIGN KEY (updated_by)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);


