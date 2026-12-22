DROP TABLE IF EXISTS address;

-- address_id,address_type,unit,building,street_number,street,postcode,country_code,latitude,longitude
CREATE TABLE ADDRESS (
  address_id UUID PRIMARY KEY,
  address_type VARCHAR2 (255) NOT NULL,
  unit VARCHAR2 (255),
  building VARCHAR2 (255),
  street_number NUMBER (5) NOT NULL,
  street VARCHAR2 (255) NOT NULL,
  postcode VARCHAR2 (10),
  country_code CHAR (2) NOT NULL,
  latitude NUMBER (9,6),
  longitude NUMBER (9,6)
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\address.csv');

-- client_id,client_type,name,contact_name,email,phone,address_id
CREATE TABLE CLIENT (
  client_id UUID PRIMARY KEY,
  client_type VARCHAR2 (255) NOT NULL,
  name VARCHAR2 (255),
  contact_name VARCHAR2 (255),
  email VARCHAR2 (255),
  phone NUMBER (20) NOT NULL,
  address_id UUID NOT NULL
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\client.csv');

-- transport_id,recorded_at,latitude,longitude
CREATE TABLE COORDINATES (
  transport_id UUID,
  recorded_at TIMESTAMP,
  latitude NUMBER (9,6) NOT NULL,
  longitude NUMBER (9,6) NOT NULL,
  PRIMARY KEY (transport_id, recorded_at)
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\coordinates.csv');

-- country_code,country_name,region
CREATE TABLE COUNTRY (
  country_code CHAR (2) PRIMARY KEY,
  country_name VARCHAR2 (255) NOT NULL,
  region VARCHAR2 (255) NOT NULL
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\country.csv');

-- delivery_id,parcel_serial_id,leg_number,transport_id,driver_staff_id,status,origin_address_id,destination_address_id,departure_time,expected_arrival_time,actual_arrival_time
CREATE TABLE DELIVERY (
  delivery_id UUID PRIMARY KEY,
  parcel_serial_id UUID NOT NULL,
  leg_number NUMBER (1) NOT NULL,
  transport_id UUID NOT NULL,
  driver_staff_id UUID,
  status VARCHAR2 (255) NOT NULL,
  origin_address_id UUID NOT NULL,
  destination_address_id UUID NOT NULL,
  departure_time TIMESTAMP NOT NULL,
  expected_arrival_time TIMESTAMP NOT NULL,
  actual_arrival_time TIMESTAMP
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\delivery.csv');

-- hub_id,name,email,phone,hub_type,address_id,unlocode
CREATE TABLE HUB (
  hub_id UUID PRIMARY KEY,
  name VARCHAR2 (255) NOT NULL,
  email VARCHAR2 (100) NOT NULL,
  phone NUMBER (20) NOT NULL,
  hub_type VARCHAR2 (255) NOT NULL,
  address_id UUID NOT NULL,
  unlocode CHAR (5) NOT NULL
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\hub.csv');

-- parcel_serial_id,sender_client_id,receiver_client_id,weight_kg,fragile,contents_description,declared_value,service_type
CREATE TABLE PARCEL (
  parcel_serial_id UUID PRIMARY KEY,
  sender_client_id UUID NOT NULL,
  receiver_client_id UUID NOT NULL,
  weight_kg NUMBER (3) NOT NULL,
  fragile VARCHAR2 (50) NOT NULL,
  contents_description VARCHAR2 (255) NOT NULL,
  declared_value NUMBER (7,2),
  service_type VARCHAR2 (50) NOT NULL
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\parcel.csv');

-- postcode,country_code,area,city,district,state
CREATE TABLE POSTCODE (
  postcode VARCHAR2 (10),
  country_code CHAR (2),
  area VARCHAR2 (50) NOT NULL,
  city VARCHAR2 (50) NOT NULL,
  district VARCHAR2 (50) NOT NULL,
  state VARCHAR2 (50) NOT NULL,  
  PRIMARY KEY (postcode, country_code)
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\postcode.csv');

-- transport_id,recorded_at,speed_kmh
CREATE TABLE SPEED (
  transport_id,
  recorded_at TIMESTAMP,
  speed_kmh NUMBER(5, 2) NOT NULL,
  PRIMARY KEY (transport_id,recorded_at)
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\speed.csv');

-- staff_id,name,email,phone,hub_id,role
CREATE TABLE STAFF (
  staff_id UUID PRIMARY KEY,
  name VARCHAR2 (50) NOT NULL,
  email VARCHAR2 (50) NOT NULL,
  phone VARCHAR2 (20) NOT NULL,
  hub_id UUID NOT NULL,
  role VARCHAR2 (50) NOT NULL
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\staff.csv');

-- event_id,parcel_serial_id,delivery_id,hub_id,event_type,event_timestamp,delay_reason
CREATE TABLE TRACKING_EVENT (
  event_id UUID PRIMARY KEY,
  parcel_serial_id UUID NOT NULL,
  delivery_id UUID,
  hub_id UUID,
  event_type VARCHAR2 (50) NOT NULL,
  event_timestamp TIMESTAMP NOT NULL,
  delay_reason VARCHAR2 (255)
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\tracking_event.csv');

-- transport_id,transport_type,registration_number,registration_date,last_maintenance_date
CREATE TABLE TRANSPORT (
  transport_id UUID PRIMARY KEY,
  transport_type VARCHAR2 (50) NOT NULL,
  registration_number VARCHAR2 (50) NOT NULL,
  registration_date TIMESTAMP NOT NULL,
  last_maintenance_date TIMESTAMP
)
AS SELECT * FROM CSVREAD('C:\Users\Just T\Documents\GitHub\logistics_ai_assistant\datasets\transport.csv');