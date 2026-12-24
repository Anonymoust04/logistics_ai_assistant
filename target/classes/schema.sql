-- Drop Tables in order from least depedendent to most dependent
DROP TABLE IF EXISTS tracking_event;
DROP TABLE IF EXISTS speed;
DROP TABLE IF EXISTS coordinates;
DROP TABLE IF EXISTS delivery;
DROP TABLE IF EXISTS parcel;
DROP TABLE IF EXISTS staff;
DROP TABLE IF EXISTS hub;
DROP TABLE IF EXISTS client;
DROP TABLE IF EXISTS address;
DROP TABLE IF EXISTS postcode;
DROP TABLE IF EXISTS country;
DROP TABLE IF EXISTS transport;

DROP TABLE IF EXISTS hub_type;
DROP TABLE IF EXISTS address_type;
DROP TABLE IF EXISTS client_type;
DROP TABLE IF EXISTS service_type;
DROP TABLE IF EXISTS transport_type;
DROP TABLE IF EXISTS delivery_status;
DROP TABLE IF EXISTS event_type;
DROP TABLE IF EXISTS delay_reason;

-- Custom Data Types in the Form of Tables 
CREATE TABLE hub_type (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO hub_type VALUES ('AIRPORT'), ('PORT'), ('OFFICE'), ('SORTING_CENTRE');

CREATE TABLE address_type (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO address_type VALUES ('HOME'), ('BUSINESS'), ('THIRD_PARTY_OFFICE'), ('HUB');

CREATE TABLE client_type (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO client_type VALUES ('PERSON'), ('BUSINESS');

CREATE TABLE service_type (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO service_type VALUES ('EXPRESS'), ('STANDARD');

CREATE TABLE transport_type (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO transport_type VALUES ('VAN'), ('TRUCK'), ('CARGO_PLANE'), ('CARGO_SHIP');

CREATE TABLE delivery_status (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO delivery_status VALUES ('WAITING'), ('TRANSPORTING'), ('ARRIVED'), ('FAILED'), ('POSTPONED');

CREATE TABLE event_type (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO event_type VALUES ('PICKED_UP'), ('ARRIVED_AT_HUB'), ('DEPARTED_HUB'), ('CUSTOMS_HOLD'), ('DELAYED'), ('OUT_FOR_DELIVERY'), ('DELIVERED'), ('DELIVERY_FAILED');

CREATE TABLE delay_reason (
    val VARCHAR(20) PRIMARY KEY
);

INSERT INTO delay_reason VALUES ('WEATHER'), ('CUSTOMS'), ('MECHANICAL'), ('ADDRESS_ISSUE'), ('OTHER');

-- country_code,country_name,region
CREATE TABLE COUNTRY (
  country_code CHAR (2) PRIMARY KEY,
  country_name VARCHAR2 (255) NOT NULL,
  region VARCHAR2 (255) NOT NULL
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\country.csv');

-- postcode,country_code,area,city,district,state
CREATE TABLE POSTCODE (
  postcode VARCHAR2 (10),
  country_code CHAR (2),
  area VARCHAR2 (50) NOT NULL,
  city VARCHAR2 (50) NOT NULL,
  district VARCHAR2 (50) NOT NULL,
  state VARCHAR2 (50) NOT NULL,  
  PRIMARY KEY (postcode, country_code)
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\postcode.csv');

-- address_id,address_type,unit,building,street_number,street,postcode,country_code,latitude,longitude
CREATE TABLE ADDRESS (
  address_id UUID PRIMARY KEY,
  address_type VARCHAR2 (20) NOT NULL REFERENCES address_type(val),
  unit VARCHAR2 (255),
  building VARCHAR2 (255),
  street_number NUMBER (5),
  street VARCHAR2 (255) NOT NULL,
  postcode VARCHAR2 (10),
  country_code CHAR (2) NOT NULL,
  latitude NUMBER (9,6),
  longitude NUMBER (9,6)
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\address.csv');

-- client_id,client_type,name,contact_name,email,phone,address_id
CREATE TABLE CLIENT (
  client_id UUID PRIMARY KEY,
  client_type VARCHAR2 (20) NOT NULL REFERENCES client_type(val),
  name VARCHAR2 (255) NOT NULL,
  contact_name VARCHAR2 (255),
  email VARCHAR2 (255) NOT NULL,
  phone VARCHAR2 (20) NOT NULL,
  address_id UUID NOT NULL
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\client.csv');

-- parcel_serial_id,sender_client_id,receiver_client_id,weight_kg,fragile,contents_description,declared_value,service_type
CREATE TABLE PARCEL (
  parcel_serial_id UUID PRIMARY KEY,
  sender_client_id UUID NOT NULL,
  receiver_client_id UUID NOT NULL,
  weight_kg NUMBER (3) NOT NULL,
  fragile VARCHAR2 (50) NOT NULL,
  contents_description VARCHAR2 (255) NOT NULL,
  declared_value NUMBER (7,2),
  service_type VARCHAR2 (20) NOT NULL REFERENCES service_type(val)
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\parcel.csv');

-- hub_id,name,email,phone,hub_type,address_id,unlocode
CREATE TABLE HUB (
  hub_id UUID PRIMARY KEY,
  name VARCHAR2 (255) NOT NULL,
  email VARCHAR2 (100) NOT NULL,
  phone VARCHAR2 (20) NOT NULL,
  hub_type VARCHAR2 (20) NOT NULL REFERENCES hub_type(val),
  address_id UUID NOT NULL,
  unlocode CHAR (5) 
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\hub.csv');

-- staff_id,name,email,phone,hub_id,role
CREATE TABLE STAFF (
  staff_id UUID PRIMARY KEY,
  name VARCHAR2 (50) NOT NULL,
  email VARCHAR2 (50) NOT NULL,
  phone VARCHAR2 (20) NOT NULL,
  hub_id UUID NOT NULL,
  role VARCHAR2 (50) NOT NULL
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\staff.csv');

-- transport_id,transport_type,registration_number,registration_date,last_maintenance_date
CREATE TABLE TRANSPORT (
  transport_id UUID PRIMARY KEY,
  transport_type VARCHAR2 (20) NOT NULL REFERENCES transport_type(val),
  registration_number VARCHAR2 (50) NOT NULL,
  registration_date TIMESTAMP NOT NULL,
  last_maintenance_date TIMESTAMP
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\transport.csv');

ALTER TABLE TRANSPORT ADD CONSTRAINT reg_num_uq UNIQUE ( registration_number );

-- delivery_id,parcel_serial_id,leg_number,transport_id,driver_staff_id,status,origin_address_id,destination_address_id,departure_time,expected_arrival_time,actual_arrival_time
CREATE TABLE DELIVERY (
  delivery_id UUID PRIMARY KEY,
  parcel_serial_id UUID NOT NULL,
  leg_number NUMBER (1) NOT NULL,
  transport_id UUID NOT NULL,
  driver_staff_id UUID,
  status VARCHAR2 (20) NOT NULL REFERENCES delivery_status(val),
  origin_address_id UUID NOT NULL,
  destination_address_id UUID NOT NULL,
  departure_time TIMESTAMP NOT NULL,
  expected_arrival_time TIMESTAMP NOT NULL,
  actual_arrival_time TIMESTAMP
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\delivery.csv');

-- event_id,parcel_serial_id,delivery_id,hub_id,event_type,event_timestamp,delay_reason
CREATE TABLE TRACKING_EVENT (
  event_id UUID PRIMARY KEY,
  parcel_serial_id UUID NOT NULL,
  delivery_id UUID,
  hub_id UUID,
  event_type VARCHAR2 (20) NOT NULL REFERENCES event_type(val),
  event_timestamp TIMESTAMP NOT NULL,
  delay_reason VARCHAR2 (20) REFERENCES delay_reason(val)
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\tracking_event.csv');

-- transport_id,recorded_at,latitude,longitude
CREATE TABLE COORDINATES (
  transport_id UUID,
  recorded_at TIMESTAMP,
  latitude NUMBER (9,6) NOT NULL,
  longitude NUMBER (9,6) NOT NULL,
  PRIMARY KEY (transport_id, recorded_at)
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\coordinates.csv');

-- transport_id,recorded_at,speed_kmh
CREATE TABLE SPEED (
  transport_id UUID,
  recorded_at TIMESTAMP,
  speed_kmh NUMBER(5, 2) NOT NULL,
  PRIMARY KEY (transport_id,recorded_at)
);
-- AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\speed.csv');


ALTER TABLE POSTCODE
    ADD CONSTRAINT postcode_country_fk FOREIGN KEY ( country_code )
      REFERENCES COUNTRY ( country_code )
      ON DELETE CASCADE;

ALTER TABLE ADDRESS
    ADD CONSTRAINT address_country_fk FOREIGN KEY ( country_code )
      REFERENCES COUNTRY ( country_code )
      ON DELETE CASCADE; 

ALTER TABLE ADDRESS
    ADD CONSTRAINT address_postcode_fk FOREIGN KEY ( postcode, country_code )
      REFERENCES POSTCODE ( postcode, country_code )
      ON DELETE CASCADE;

ALTER TABLE PARCEL
    ADD CONSTRAINT parcel_sender_fk FOREIGN KEY ( sender_client_id )
      REFERENCES CLIENT ( client_id )
      ON DELETE CASCADE;

ALTER TABLE PARCEL
    ADD CONSTRAINT parcel_receiver_fk FOREIGN KEY ( receiver_client_id )
      REFERENCES CLIENT ( client_id )
      ON DELETE CASCADE;

ALTER TABLE HUB
    ADD CONSTRAINT hub_address_fk FOREIGN KEY ( address_id )
      REFERENCES ADDRESS ( address_id )
      ON DELETE CASCADE;

ALTER TABLE STAFF 
    ADD CONSTRAINT staff_hub_fk FOREIGN KEY ( hub_id )
      REFERENCES HUB ( hub_id )
      ON DELETE CASCADE;

ALTER TABLE DELIVERY
    ADD CONSTRAINT delivery_parcel_fk FOREIGN KEY ( parcel_serial_id )
      REFERENCES PARCEL ( parcel_serial_id )
      ON DELETE CASCADE;

ALTER TABLE DELIVERY
    ADD CONSTRAINT delivery_transport_fk FOREIGN KEY ( transport_id )
      REFERENCES TRANSPORT ( transport_id )
      ON DELETE CASCADE;

ALTER TABLE DELIVERY
    ADD CONSTRAINT delivery_staff_fk FOREIGN KEY ( driver_staff_id )
      REFERENCES STAFF ( staff_id )
      ON DELETE CASCADE;

ALTER TABLE DELIVERY
    ADD CONSTRAINT delivery_origin_fk FOREIGN KEY ( origin_address_id )
      REFERENCES ADDRESS ( address_id )
      ON DELETE CASCADE;

ALTER TABLE DELIVERY
    ADD CONSTRAINT delivery_dest_fk FOREIGN KEY ( destination_address_id )
      REFERENCES ADDRESS ( address_id )
      ON DELETE CASCADE;

ALTER TABLE TRACKING_EVENT
    ADD CONSTRAINT tracking_parcel_fk FOREIGN KEY ( parcel_serial_id )
      REFERENCES PARCEL ( parcel_serial_id )
      ON DELETE CASCADE;
    
ALTER TABLE TRACKING_EVENT
    ADD CONSTRAINT tracking_delivery_fk FOREIGN KEY ( delivery_id )
      REFERENCES DELIVERY ( delivery_id )
      ON DELETE CASCADE;

ALTER TABLE TRACKING_EVENT
    ADD CONSTRAINT tracking_hub_fk FOREIGN KEY ( hub_id )
      REFERENCES HUB ( hub_id )
      ON DELETE CASCADE;

ALTER TABLE COORDINATES
    ADD CONSTRAINT coordinates_transport_fk FOREIGN KEY ( transport_id )
      REFERENCES TRANSPORT ( transport_id )
      ON DELETE CASCADE;

ALTER TABLE SPEED
    ADD CONSTRAINT speed_transport_fk FOREIGN KEY ( transport_id )
      REFERENCES TRANSPORT ( transport_id )
      ON DELETE CASCADE;