-- data dumy for m_biodata
insert into m_biodata (fullname, image, image_path, mobile_phone) values
('Ahmad Basuki', '', '', 12345), --1
('Dina Amalia', '', '', 12345),
('Dr. Andi Gunawan', '', '/img/dokter1.jpg', 12345),
('Dr. Anisa Pratiwi', '', '/img/dokter2.jpg', 23456),
('Dr. Budi Santoso', '', '/img/dokter3.jpg', 34567),
('Dr. Citra Dewi', '', '/img/dokter4.jpg', 45678),
('Dr. Dharma Prabowo', '', '/img/dokter5.jpg', 56789),
('Dr. Elvira Susanto', '', '/img/dokter6.jpg', 67890),
('Dr. Fajar Ibrahim', '', '/img/dokter7.jpg', 78901),
('Dr. Gita Pramudita', '', '/img/dokter8.jpg', 89012), --10
('Dr. Harsono Widodo', '', '/img/dokter9.jpg', 90123),
('Dr. Indah Sari', '', '/img/dokter10.jpg', 01234),
('Dr. Anya', '', '', 383444),
('Dr. Bela', '', '', 43839),
('Dr. Catur', '', '', 634344), --15
('Dr. Deni', '', '', 98454957),
('Dr. Ega', '', '', 23726372),
('Dr. Firman','','',36272737),
('Dr. Agung','','',634347),
('Dr. Firli','','',3569347) --20


;

-- data dumy for m_user
INSERT INTO m_user (biodata_id, role_id, email, password, is_locked)
VALUES
    (1, 1, 'user1@email.com', 'password1', 'false'),
    (2, 2, 'user2@email.com', 'password2', 'false'),
    (3, 3, 'user3@email.com', 'password3', 'false'),
    (4, 3, 'user4@email.com', 'password4', 'false');

-- data dumy for m_doctor
insert into m_doctor (biodata_id, str) values
(3, 34567), --1
(4, 45678),
(5, 56789),
(6, 67890),
(7, 78901), --5
(8, 89012),
(9, 90123),
(10, 01234),
(11, 12345),
(12, 23456), --10
(13,12323),
(14, 1237263),
(15, 647637),
(16, 387483),
(17, 278734), --15
(18, 634622),
(19, 567363),
(20, 364374)
;

-- data dumy for t_doctor_office
insert into t_doctor_office (doctor_id, medical_facility_id, specialization, start_date, end_date) values
(1, 1, 'Bedah Umum', '2018-01-01', '2021-01-01'),
(2, 2, 'Gigi dan Mulut', '2018-01-01', '2020-01-01'),
(3, 2, 'Bedah Saraf','2019-02-01', null),
(4, 7, 'Orthopedi','2019-02-01', null),
(5, 3, 'Kulit dan Kelamin','2019-02-01', null),
(6, 4, 'ObGin','2018-02-01', null),
(7, 4, 'THT','2020-02-01', null),
(8, 5, 'Urologi','2018-02-01', null),
(9, 5, 'Mata','2018-02-01', null),
(10, 6, 'Gizi','2019-02-01', null),
(1, 2, 'Bedah Umum', '2021-01-02', null),
(2, 7, 'Gigi dan Mulut', '2020-02-02', null),
(2, 8, 'Gigi dan Mulut', '2020-10-01', null),
(3, 4, 'Bedah Saraf','2022-02-01', null),
(11, 2, 'Bedah Umum', '2021-01-02', null),
(12, 2, 'Bedah Umum', '2021-01-02', null),
(13, 4, 'Bedah Umum', '2021-01-02', null),
(14, 4, 'Bedah Umum', '2021-01-02', null),
(15, 1, 'Bedah Umum', '2021-01-02', null),
(16, 3, 'Bedah Umum', '2021-01-02', null),
(17, 2, 'THT', '2021-01-02', null),
(18, 4, 'THT', '2021-01-02', null),
(3, 9, 'Bedah Saraf','2023-02-01', null)
;

-- data dumy for t_doctor_treatment
insert into t_doctor_treatment (doctor_id, name) values
(1, 'Operasi Usus Buntu'),
(2, 'Pembersihan Gigi'),
(3, 'Operasi Saraf Tulang Belakang'),
(4, 'Pemasangan Tulang Logam'),
(5, 'Laser Therapy'),  --5
(6, 'Kontrol Kandungan'),
(7, 'Operasi Telinga'),
(8, 'Operasi Prostat'),
(9, 'Operasi Mata'),
(10, 'Kontrol Nutrisi'),  --10
(2, 'Pemasangan Behel Gigi'),
(2, 'Perawatan Akar Gigi'),
(11, 'Operasi reseksi usus'),
(12, 'Operasi reseksi usus'),
(13, 'Operasi reseksi usus'),
(14, 'Operasi reseksi usus'),
(15, 'Operasi reseksi usus'),
(16, 'Operasi reseksi usus'),
(17, 'Pembersihan Telinga'),
(18, 'Pembersihan Telinga'),   --20
(3, 'Konsultasi Online'),
(10, 'Konsultasi Online')
;

-- data dumy for m_medical_facility
insert into m_medical_facility (name, medical_facility_category_id, location_id, full_address) values
('RS Sentosa', 1, 6, 'Tj. Priok, Jakarta Utara'), --1
('RS Sehat Ceria',1,10, 'Kemang, Jakarta Selatan'), --2
('RS Gigi Cemerlang',1, 5, 'Jagakarsa, Jakarta Selatan'), --3
('RS Hermina',1,10, 'Kemang, Jakarta Selatan'), --4
('RS Bethesda',1,9, 'Kota Baru, Yogyakarta'), --5
('RS Panti Rini',1,7, 'Kalasan, Sleman'), --6
('RS Mitra Sehat',1,8, 'Jl Wates Ngemplak, Balecatur, Kec. Gamping, Kab. Sleman'),
('Klinik Joy Dental',2,11, 'Jl Kaliurang KM.5, Caturtunggal, Kec. Depok, Kab. Sleman'),
('Klinik Online',4,4, 'Online, Indonesia')
;

-- data dumy for m_location
insert into m_location (name, parent_id, location_level_id) values
('Jakarta Selatan', null, 1),
('Jakarta Utara', null, 1),
('Sleman', null, 1),
('Yogyakarta', null, 1),
('Jagakarsa', 1, 2),
('Tj. Priok', 2, 2),
('Kalasan', 3, 2),
('Gamping', 3, 2),
('KotaBaru',4,2),
('Kemang',1,2),
('Depok',3,2)
;

-- data dummy for m_location_level
insert into m_location_level (name, abbreviation) values
('Kota', 'Kota'),
('Kecamatan', 'Kec.');

-- data dumy for m_menu
insert into m_menu (name, url, parent_id, big_icon, small_icon)values
('Pengaturan', '#pengaturan',null,'settings', 'settings'),
('Cari Dokter', '#CrD',null,'medical_services', 'medical_services'),
('Cari Obat', '#CrO',null,'medication_liquid', 'medication_liquid'),
('Profil', 'http://localhost:80/psl',null,'manage_accounts', 'manage_accounts'),
('Hubungan Pasien', 'http://localhost:80/hubunganpasien',null,'supervisor_account', 'supervisor_account'),
('Golongan Darah', '#goldar',null,'bloodtype', 'bloodtype'),
('Jenjang Pendidikan', '#jenpend',null,'school', 'school'),
('Spesialisasi', 'http://localhost:80/spesialisasidokter',null,'workspace_premium', 'workspace_premium'),
('Bank', '#bank',19,'account_balance', 'account_balance'),
('Cara Pembayaran', '#bayar',19,'payments', 'payments'),
('Spesialisasi Dokter', 'http://localhost:80/spesialisasidokter',null,'medical_information', 'medical_information'),
('Tindakan Dokter', '#tindakan',null,'emergency', 'emergency'),
('Kurir', '#admin',null,'local_shipping', 'local_shipping'),
('Jenis Kurir', '#faskes',null,'local_shipping', 'local_shipping'),
('Pasien', '#pasien',null,'personal_injury', 'personal_injury'),
('Saldo', '#saldo',null,'account_balance_wallet', 'account_balance_wallet'),
('Rencana Kedatangan', '#periksa',null,'work_history', 'work_history'),
('Produk Kesehatan', '#prodkes',null,'local_pharmacy', 'local_pharmacy'),
('Transaksi', '#transaction',null,'currency_exchange', 'currency_exchange'),
('Atur Akses Menu', '#aksesmenu', 1,'settings_accessibility', 'settings_accessibility'),
('Nominal E-Wallet', '#dompet', 19,'paid', 'paid'),
('Kategori Produk', '#obat', 18,'vaccines', 'vaccines'),
('Segmen Produk', '#obat', 18,'medication', 'medication'),
('Hak Akses', 'http://localhost:80/hak', null,'vpn_key', 'vpn_key')
;

-- data dumy for m_menu_role
insert into m_menu_role (menu_id, role_id)values
(1, 1),
(2, 1),(2, 2),(2, 3),(2, 5),
(3, 1),(3, 2),(3, 3),(3, 5),
(4, 2),(4, 3),
(5, 1),
(6, 1),
(7, 1),
(8, 1),
(9, 1),
(10, 1),
(11, 3),
(12, 3),
(13, 1),
(14, 4),
(15, 2),
(16, 2),
(17, 2),
(18, 1),
(19, 1),
(20, 1),
(21, 1),
(22, 1),
(23, 1),
(24, 1)
;

-- data dummy for m_role 
insert into m_role (name, code)values
('Admin', 'ROLE_ADMIN'),
('Pasien', 'ROLE_PASIEN'),
('Dokter', 'ROLE_DOKTER'),
('Faskes', 'ROLE_FASKES'),
('Public', 'ROLE_PUBLIC')
;

-- data dummy m_customer
INSERT INTO m_customer (biodata_id, dob, gender, blood_group_id, rhesus_type, height, weight)
VALUES
    (1, '2005-10-13', 'P', 1, 'POSI', 10, 10),
    (2, '2005-10-13', 'L', 2, 'POSI', 10, 10),
    (3, '2005-10-13', 'P', 3, 'NEGA', 10, 10);


    -- data dummy m_customer_member
INSERT INTO m_customer_member (parent_biodata_id, customer_id, customer_relation_id)
VALUES
    (1, 1, 1),
    (2, 2, 2),
    (3, 3, 3);

    -- data dummy m_customer_relation

    INSERT INTO m_customer_relation (name)
VALUES
    ('Ayah'),
    ('Ibu'),
    ('Anak');

    -- data dummy t_appointment

    INSERT INTO t_appointment (customer_id, doctor_office_id, doctor_office_schedule_id, doctor_office_treatment_id, appointment_date)
VALUES
    (1, 1, 1, 1, '2023-10-13'),
    (2, 2, 2, 2, '2020-09-12'),
    (3, 3, 3, 3, '2005-09-12');
    
    -- data dummy t_customer_chat

    INSERT INTO t_customer_chat (customer_id, doctor_id)
VALUES
    (1, 1),
    (2, 2),
    (3, 3);
    

-- data dummy t_customer_chat_history

    INSERT INTO t_customer_chat_history (customer_chat_id, chat_content)
VALUES
    (1, 'Halo 1'),
    (2, 'Halo 2'),
    (3, 'Halo 3');

-- data dummy m_doctor_education
insert into m_doctor_education (doctor_id, education_level_id, institution_name, major, start_year, end_year, is_last_education) values 
(1, 1, 'Universitas Gadjah Mada', 'Kedokteran', '2012', '2016', false),
(2, 1, 'Universitas Islam Sultan Agung', 'Kedokteran Gigi', '2012', '2016', false),
(3, 1, 'Universitas Airlangga', 'Kedokteran Umum', '2012', '2016', false),
(4, 1, 'Universitas Indonesia', 'Kedokteran', '2012', '2016', false),
(5, 1, 'Universitas Brawijaya', 'Kedokteran', '2012', '2016', false),
(6, 1, 'Universitas Airlangga', 'Kedokteran', '2012', '2016', false),
(7, 1, 'Universitas Sebelas Maret', 'Kedokteran', '2012', '2016', false),
(8, 1, 'Universitas Muhammadiyah Malang', 'Kedokteran', '2012', '2016', false),
(9, 1, 'Universitas Gadjah Mada', 'Kedokteran', '2012', '2016', false),
(10, 1, 'Universitas Gadjah Mada', 'Kedokteran', '2012', '2016', false),
(1, 2, 'Universitas Gadjah Mada', 'Spesialis Bedah', '2016', '2018', true),
(2, 2, 'Universitas Muhammadiyah Yogyakarta', 'Spesialis Gigi dan Mulut', '2016', '2018', true),
(3, 2, 'Universitas Diponegoro', 'Spesialis Bedah Saraf', '2016', '2018', true),
(4, 2, 'Universitas Indonesia', 'Spesialis Orthopedi', '2016', '2018', true),
(5, 2, 'Universitas Brawijaya', 'Spesialis Kulit', '2016', '2018', true),
(6, 2, 'Universitas Airlangga', 'Spesialis ObGin', '2016', '2018', true),
(7, 2, 'Universitas Sebelas Maret', 'Spesialis THT', '2016', '2018', true),
(8, 2, 'Universitas Muhammadiyah Malang', 'Spesialis ObGin', '2016', '2018', true),
(9, 2, 'Universitas Gadjah Mada', 'Spesialis Urologi', '2016', '2018', true),
(10, 2, 'Universitas Gadjah Mada', 'Spesialis Gizi', '2016', '2018', true),
(11, 1, 'Universitas Airlangga', 'Kedokteran Umum', '2016', '2020', false),
(12, 1, 'Universitas Indonesia', 'Kedokteran', '2016', '2020', false),
(13, 1, 'Universitas Brawijaya', 'Kedokteran', '2016', '2020', false),
(14, 1, 'Universitas Airlangga', 'Kedokteran', '2016', '2020', false),
(15, 1, 'Universitas Sebelas Maret', 'Kedokteran', '2016', '2020', false),
(16, 1, 'Universitas Muhammadiyah Malang', 'Kedokteran', '2016', '2020', false),
(17, 1, 'Universitas Gadjah Mada', 'Kedokteran', '2016', '2020', false),
(18, 1, 'Universitas Islam Sultan Agung', 'Kedokteran', '2016', '2020', false)
;

-- data dummy m_specialization
insert into m_specialization (name) values
('Bedah Umum'), --1
('Gigi dan Mulut'),
('Bedah Saraf'),
('Orthopedi'),
('Kulit dan Kelamin'), --5
('ObGin'),
('THT'),
('Urologi'),
('Mata'),
('Gizi');

-- data dumy t_current_specialization
insert into t_current_doctor_specialization (doctor_id, specialization_id) values 
(1,1),
(2,2),
(3,3),
(4,4),
(5,5),
(6,6),
(7,7),
(8,8),
(9,9),
(10,10),
(11,1),
(12,1),
(13,1),
(14,1),
(15,1),
(16,1),
(17,7),
(18,7)
;


-- data dummy for m_education_level
insert into m_education_level(name)values
('S1'),
('S2');


-- data dummy for m_medical_facility_category
insert into m_medical_facility_category(name)values
('Rumah Sakit'),
('Klinik'),
('Puskesmas'),
('Praktek Umum');


-- data dummy for m_medical_facility_schedule
insert into m_medical_facility_schedule(medical_facility_id, day, time_schedule_start, time_schedule_end)values
(7, 'Senin', '08:00', '13:00'),  -- 1
(7, 'Rabu', '08:00', '12:00'),
(7, 'Jumat', '08:00', '11:00'),
(8, 'Selasa', '16:00', '20:00'),
(8, 'Kamis', '16:00', '20:00'),
(4, 'Senin', '10:00', '14:00'),
(4, 'Kamis', '10:00', '13:00'),
(1, 'Selasa', '13:00', '18:00'),
(2, 'Rabu', '09:00', '15:00'),
(3, 'Jumat', '15:00', '20:00'),  -- 10
(5, 'Rabu', '10:00', '17:00'),
(6, 'Sabtu', '10:00', '14:00'),
(2, 'Jumat', '15:00', '20:00'),
(8, 'Jumat', '18:00', '21:00'),
(7, 'Selasa', '08:00', '15:00'),  -- 15
(9, 'Kamis', '13:00', '16:00')
;


-- data dummy for t_doctor_office_schedule
insert into t_doctor_office_schedule(doctor_id, medical_facility_schedule_id, slot)values
(2, 1, 10),
(2, 2, 10),
(2, 3, 10),
(2, 4, 8),
(2, 5, 8),
(3, 6, 10),
(3, 7, 10),
(4, 3, 10),
(3, 9, 10),
(5, 10, 10),
(6, 7, 10),
(7, 6, 10),
(8, 11, 10),
(9, 11, 10),
(10, 12, 10),
(1, 13, 10),
(2, 14, 10),
(4, 15, 10),
(3, 16, 10)
;


-- data dummy for t_doctor_office_treatment
insert into t_doctor_office_treatment(doctor_office_id, doctor_treatment_id)values
(12, 2), -- 1
(12, 11),
(12, 12),
(13, 2),
(13, 11),
(14, 3),
(7, 7),
(9, 9),
(11, 1),
(3, 3),  -- 10
(4, 4),
(5, 5),
(6, 6),
(8, 8),
(10, 10),  --15
(23, 21)
;


-- data dummy for t_doctor_office_treatment_price
insert into t_doctor_office_treatment_price(doctor_office_treatment_id, price, price_start_from, price_until_from)values
(1, 30000, 100000, 200000),
(2, 30000, 120000, 250000),
(3, 30000, 150000, 280000),
(4, 35000, 110000, 200000),
(5, 35000, 125000, 250000),
(6, 33000, 350000, 650000),
(7, 33000, 300000, 550000),
(8, 30000, 1000000, 1500000),
(9, 30000, 500000, 900000),
(10, 35000, 350000, 650000),
(11, 40000, 450000, 900000),
(12, 45000, 850000, 1500000),
(13, 42000, 300000, 500000),
(14, 32000, 1800000, 5000000),
(15, 43000, 150000, 350000),
(16, 40000, 40000, 50000)
;

