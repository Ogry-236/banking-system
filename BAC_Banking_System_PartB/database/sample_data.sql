USE bac_banking;
-- Ten sample customer records. Passwords/users are created through the application
-- so that the password hashing utility generates valid hashes.
INSERT INTO customers(first_name,surname,address,contact_information,employed,employer_name,employer_address) VALUES
('Kabelo','Molefe','Block 8, Gaborone','712000001',TRUE,'ABC Holdings','Plot 100, Gaborone'),
('Thato','Kgosidintsi','Broadhurst, Gaborone','712000002',TRUE,'Botswana Finance','CBD, Gaborone'),
('Naledi','Motsamai','Phase 2, Gaborone','712000003',FALSE,NULL,NULL),
('Boitumelo','Ramosinyi','Mogoditshane','712000004',TRUE,'Retail Botswana','Commerce Park'),
('Lesego','Mooketsi','Tlokweng','712000005',FALSE,NULL,NULL),
('Onalenna','Dube','Block 6, Gaborone','712000006',TRUE,'Tech Solutions','Fairgrounds'),
('Masego','Kelebeng','Gaborone West','712000007',TRUE,'City Clinic','Gaborone'),
('Phenyo','Tlhagale','Broadhurst','712000008',FALSE,NULL,NULL),
('Tshepo','Mothibi','Block 3, Gaborone','712000009',TRUE,'BuildPro','Kgale View'),
('Amantle','Sebego','Extension 12, Gaborone','712000010',TRUE,'Learning Centre','Main Mall');
