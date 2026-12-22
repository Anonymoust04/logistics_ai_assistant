DROP TABLE IF EXISTS address;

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
AS SELECT * FROM CSVREAD('/datasets/address.csv');