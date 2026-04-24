-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 01, 2025 at 11:08 AM
-- Server version: 10.4.27-MariaDB
-- PHP Version: 8.2.0

USE SaudiCareHospitalSystem;
SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `hospitaldb`
--

-- --------------------------------------------------------

--
-- Table structure for table `account`
--

CREATE TABLE `account` (
  `Account_No` int(11) NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(255) NOT NULL,
  `Admin_ID` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `account`
--


-- --------------------------------------------------------

--
-- Table structure for table `administrator`
--

CREATE TABLE `administrator` (
  `Admin_ID` int(11) NOT NULL,
  `Fname` varchar(50) NOT NULL,
  `Lname` varchar(50) NOT NULL,
  `AdGender` varchar(10) DEFAULT NULL,
  `AdPhone_no` varchar(15) DEFAULT NULL,
  `AdBDate` date DEFAULT NULL,
  `AdEmail` varchar(100) DEFAULT NULL,
  `AdName` varchar(50) DEFAULT NULL,
  `Department` varchar(50) DEFAULT NULL,
  `Salary` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `administrator`
--


-- --------------------------------------------------------

--
-- Table structure for table `appointment`
--

CREATE TABLE `appointment` (
  `Appointment_ID` int(11) NOT NULL,
  `Patient_ID` int(11) DEFAULT NULL,
  `Doctor_ID` int(11) DEFAULT NULL,
  `Appointment_Time_Date` datetime DEFAULT NULL,
  `Status` varchar(50) DEFAULT 'Scheduled'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `appointment`
--


-- --------------------------------------------------------

--
-- Table structure for table `bill`
--

CREATE TABLE `bill` (
  `Bill_ID` int(11) NOT NULL,
  `Patient_ID` int(11) NOT NULL,
  `Status` varchar(50) DEFAULT 'Unpaid',
  `Amount` decimal(10,2) DEFAULT NULL,
  `Payment_Method` varchar(50) DEFAULT NULL,
  `Bill_Date` date DEFAULT NULL,
  `Payment_Date` date DEFAULT NULL,
  `Cardholder_Name` varchar(100) DEFAULT NULL,
  `Card_Number` varchar(20) DEFAULT NULL,
  `Expiration_Date` varchar(7) DEFAULT NULL,
  `CVV` varchar(4) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bill`
--


-- --------------------------------------------------------

--
-- Table structure for table `doctor`
--

CREATE TABLE `doctor` (
  `Doctor_ID` int(11) NOT NULL,
  `Fname` varchar(50) NOT NULL,
  `Lname` varchar(50) NOT NULL,
  `Gender` varchar(10) DEFAULT NULL,
  `Phone_no` varchar(15) DEFAULT NULL,
  `Specialization` varchar(100) DEFAULT NULL,
  `Work_Shift` varchar(50) DEFAULT NULL,
  `Email` varchar(100) DEFAULT NULL,
  `Salary` decimal(10,2) DEFAULT NULL,
  `B_Date` date DEFAULT NULL,
  `Username` varchar(255) NOT NULL,
  `Password` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `doctor`
--


-- --------------------------------------------------------

--
-- Table structure for table `doctor_updates_patientrecord`
--

CREATE TABLE `doctor_updates_patientrecord` (
  `Doctor_ID` int(11) NOT NULL,
  `Patient_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `doctor_updates_patientrecord`
--


-- --------------------------------------------------------

--
-- Table structure for table `doctor_views_patientrecord`
--

CREATE TABLE `doctor_views_patientrecord` (
  `Doctor_ID` int(11) NOT NULL,
  `Patient_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `doctor_views_patientrecord`
--


-- --------------------------------------------------------

--
-- Table structure for table `patient`
--

CREATE TABLE `patient` (
  `Patient_ID` int(11) NOT NULL,
  `Fname` varchar(50) NOT NULL,
  `Lname` varchar(50) NOT NULL,
  `Gender` varchar(10) DEFAULT NULL,
  `DOB` date DEFAULT NULL,
  `Phone_no` varchar(15) DEFAULT NULL,
  `Email` varchar(100) DEFAULT NULL,
  `Insurance` varchar(100) DEFAULT NULL,
  `Insurance_ID` varchar(50) DEFAULT NULL,
  `Username` varchar(25) NOT NULL,
  `Password` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patient`
--


-- --------------------------------------------------------

--
-- Table structure for table `patient_issues_prescription`
--

CREATE TABLE `patient_issues_prescription` (
  `Patient_ID` int(11) NOT NULL,
  `Prescription_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patient_issues_prescription`
--


-- --------------------------------------------------------

--
-- Table structure for table `patient_pays_bill`
--

CREATE TABLE `patient_pays_bill` (
  `Patient_ID` int(11) NOT NULL,
  `Bill_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patient_pays_bill`
--


-- --------------------------------------------------------

--
-- Table structure for table `patient_record`
--

CREATE TABLE `patient_record` (
  `Patient_ID` int(11) NOT NULL,
  `Current_Medicine` text DEFAULT NULL,
  `Medical_History` text DEFAULT NULL,
  `Family_History` text DEFAULT NULL,
  `Diagnosis` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patient_record`
--


-- --------------------------------------------------------

--
-- Table structure for table `prescription`
--

CREATE TABLE `prescription` (
  `Prescription_ID` int(11) NOT NULL,
  `Medicine_name` varchar(100) DEFAULT NULL,
  `Quantity` int(11) DEFAULT NULL,
  `Dosage` varchar(100) DEFAULT NULL,
  `Issue_Date` date DEFAULT NULL,
  `Medication_Price` decimal(10,2) DEFAULT NULL,
  `Appointment_ID` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--
CREATE TABLE `medication` (
  `Medication_Name` varchar(100) NOT NULL,
  `Medication_Price` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `account`
--
ALTER TABLE `account`
  ADD PRIMARY KEY (`Account_No`),
  ADD KEY `Admin_ID` (`Admin_ID`);

--
-- Indexes for table `administrator`
--
ALTER TABLE `administrator`
  ADD PRIMARY KEY (`Admin_ID`);

--
-- Indexes for table `appointment`
--
ALTER TABLE `appointment`
  ADD PRIMARY KEY (`Appointment_ID`),
  ADD KEY `Patient_ID` (`Patient_ID`),
  ADD KEY `Doctor_ID` (`Doctor_ID`);

--
-- Indexes for table `bill`
--
ALTER TABLE `bill`
  ADD PRIMARY KEY (`Bill_ID`),
  ADD KEY `Patient_ID` (`Patient_ID`);

--
-- Indexes for table `doctor`
--
ALTER TABLE `doctor`
  ADD PRIMARY KEY (`Doctor_ID`);

--
-- Indexes for table `doctor_updates_patientrecord`
--
ALTER TABLE `doctor_updates_patientrecord`
  ADD PRIMARY KEY (`Doctor_ID`,`Patient_ID`),
  ADD KEY `Patient_ID` (`Patient_ID`);

--
-- Indexes for table `doctor_views_patientrecord`
--
ALTER TABLE `doctor_views_patientrecord`
  ADD PRIMARY KEY (`Doctor_ID`,`Patient_ID`),
  ADD KEY `Patient_ID` (`Patient_ID`);

--
-- Indexes for table `patient`
--
ALTER TABLE `patient`
  ADD PRIMARY KEY (`Patient_ID`);

--
-- Indexes for table `patient_issues_prescription`
--
ALTER TABLE `patient_issues_prescription`
  ADD PRIMARY KEY (`Patient_ID`,`Prescription_ID`),
  ADD KEY `Prescription_ID` (`Prescription_ID`);

--
-- Indexes for table `patient_pays_bill`
--
ALTER TABLE `patient_pays_bill`
  ADD PRIMARY KEY (`Patient_ID`,`Bill_ID`),
  ADD KEY `Bill_ID` (`Bill_ID`);

--
-- Indexes for table `patient_record`
--
ALTER TABLE `patient_record`
  ADD PRIMARY KEY (`Patient_ID`);

--
-- Indexes for table `prescription`
--
ALTER TABLE `prescription`
  ADD PRIMARY KEY (`Prescription_ID`),
  ADD KEY `fk_appointment_id` (`Appointment_ID`);

--
-- AUTO_INCREMENT for dumped tables
--
ALTER TABLE `medication`
  ADD PRIMARY KEY (`Medication_Name`);
--
-- AUTO_INCREMENT for table `account`
--
ALTER TABLE `account`
  MODIFY `Account_No` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `administrator`
--
ALTER TABLE `administrator`
  MODIFY `Admin_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `appointment`
--
ALTER TABLE `appointment`
  MODIFY `Appointment_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT for table `bill`
--
ALTER TABLE `bill`
  MODIFY `Bill_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `doctor`
--
ALTER TABLE `doctor`
  MODIFY `Doctor_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT for table `patient`
--
ALTER TABLE `patient`
  MODIFY `Patient_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT for table `prescription`
--
ALTER TABLE `prescription`
  MODIFY `Prescription_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `account`
--
ALTER TABLE `account`
  ADD CONSTRAINT `account_ibfk_1` FOREIGN KEY (`Admin_ID`) REFERENCES `administrator` (`Admin_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `appointment`
--
ALTER TABLE `appointment`
  ADD CONSTRAINT `appointment_ibfk_1` FOREIGN KEY (`Patient_ID`) REFERENCES `patient` (`Patient_ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `appointment_ibfk_2` FOREIGN KEY (`Doctor_ID`) REFERENCES `doctor` (`Doctor_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `bill`
--
ALTER TABLE `bill`
  ADD CONSTRAINT `bill_ibfk_1` FOREIGN KEY (`Patient_ID`) REFERENCES `patient` (`Patient_ID`);

--
-- Constraints for table `doctor_updates_patientrecord`
--
ALTER TABLE `doctor_updates_patientrecord`
  ADD CONSTRAINT `doctor_updates_patientrecord_ibfk_1` FOREIGN KEY (`Doctor_ID`) REFERENCES `doctor` (`Doctor_ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `doctor_updates_patientrecord_ibfk_2` FOREIGN KEY (`Patient_ID`) REFERENCES `patient_record` (`Patient_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `doctor_views_patientrecord`
--
ALTER TABLE `doctor_views_patientrecord`
  ADD CONSTRAINT `doctor_views_patientrecord_ibfk_1` FOREIGN KEY (`Doctor_ID`) REFERENCES `doctor` (`Doctor_ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `doctor_views_patientrecord_ibfk_2` FOREIGN KEY (`Patient_ID`) REFERENCES `patient_record` (`Patient_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `patient_issues_prescription`
--
ALTER TABLE `patient_issues_prescription`
  ADD CONSTRAINT `patient_issues_prescription_ibfk_1` FOREIGN KEY (`Patient_ID`) REFERENCES `patient` (`Patient_ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `patient_issues_prescription_ibfk_2` FOREIGN KEY (`Prescription_ID`) REFERENCES `prescription` (`Prescription_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `patient_pays_bill`
--
ALTER TABLE `patient_pays_bill`
  ADD CONSTRAINT `patient_pays_bill_ibfk_1` FOREIGN KEY (`Patient_ID`) REFERENCES `patient` (`Patient_ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `patient_pays_bill_ibfk_2` FOREIGN KEY (`Bill_ID`) REFERENCES `bill` (`Bill_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `patient_record`
--
ALTER TABLE `patient_record`
  ADD CONSTRAINT `patient_record_ibfk_1` FOREIGN KEY (`Patient_ID`) REFERENCES `patient` (`Patient_ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `prescription`
--
ALTER TABLE `prescription`
  ADD CONSTRAINT `fk_appointment_id` FOREIGN KEY (`Appointment_ID`) REFERENCES `appointment` (`Appointment_ID`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;



-- Sample data for administrator
INSERT INTO `administrator` 
(`Admin_ID`, `Fname`, `Lname`, `AdGender`, `AdPhone_no`, `AdBDate`, `AdEmail`, `AdName`, `Department`, `Salary`)
VALUES 
(1, 'Ahmed', 'Al-Faisal', 'Male', '055-123-4567', '1980-05-12', 'ahmed.alfaisal@example.com', 'Ahmed Al-Faisal', 'IT', 80000.00),
(2, 'Fatimah', 'Al-Mutairi', 'Female', '050-987-6543', '1992-07-20', 'fatimah.almutairi@example.com', 'Fatimah Al-Mutairi', 'HR', 75000.00),
(3, 'Khalid', 'Al-Saud', 'Male', '056-234-5678', '1985-03-25', 'khalid.alsaud@example.com', 'Khalid Al-Saud', 'Finance', 90000.00),
(4, 'Noura', 'Al-Shahrani', 'Female', '053-345-6789', '1988-10-10', 'noura.alshahrani@example.com', 'Noura Al-Shahrani', 'Marketing', 85000.00);


-- Sample data for account
INSERT INTO `account` 
(`Account_No`, `Username`, `Password`, `Admin_ID`)
VALUES 
(1, 'ahmed.alfaisal', 'password123', 1),
(2, 'fatimah.almutairi', 'password456', 2),
(3, 'khalid.alsaud', 'password789', 3),
(4, 'noura.alshahrani', 'password101', 4);



INSERT INTO `medication` (`Medication_Name`, `Medication_Price`) VALUES
('Amoxicillin', '5.00'),
('Aspirin', '1.80'),
('Atorvastatin', '4.60'),
('Azithromycin', '7.20'),
('Ciprofloxacin', '6.25'),
('Ibuprofen', '3.75'),
('Lisinopril', '2.90'),
('Metformin', '4.40'),
('Omeprazole', '3.10'),
('Paracetamol', '2.50');


DELETE FROM `doctor`; -- Remove old data

INSERT INTO `doctor` 
(`Doctor_ID`, `Fname`, `Lname`, `Gender`, `Phone_no`, `Specialization`, `Work_Shift`, `Email`, `Salary`, `B_Date`, `Username`, `Password`)
VALUES 
(1, 'Dr. Saeed', 'Al-Harbi', 'Male', '050-200-1111', 'Cardiology', 'Day', 'saeed.alharbi@example.com', 150000.00, '1975-01-25', 'dr.saeed', 'drpass123'),
(2, 'Dr. Fatima', 'Al-Rahman', 'Female', '050-200-2222', 'Dermatology', 'Night', 'fatima.alrahman@example.com', 130000.00, '1980-02-15', 'dr.fatima', 'drpass456'),
(3, 'Dr. Mohammed', 'Al-Qarni', 'Male', '050-200-3333', 'Neurology', 'Day', 'mohammed.alqarni@example.com', 140000.00, '1985-03-10', 'dr.mohammed', 'drpass789'),
(4, 'Dr. Huda', 'Al-Zahrani', 'Female', '050-200-4444', 'Pediatrics', 'Night', 'huda.alzahrani@example.com', 120000.00, '1990-04-05', 'dr.huda', 'drpass101'),
(5, 'Dr. Khalid', 'Al-Omari', 'Male', '050-200-5555', 'Surgery', 'Day', 'khalid.alomari@example.com', 160000.00, '1978-06-30', 'dr.khalid', 'drpass102'),
(6, 'Dr. Nora', 'Al-Dosari', 'Female', '050-200-6666', 'Gynecology', 'Night', 'nora.aldosari@example.com', 135000.00, '1982-07-14', 'dr.nora', 'drpass103'),
(7, 'Dr. Abdul', 'Al-Hussein', 'Male', '050-200-7777', 'Orthopedics', 'Day', 'abdul.alhussein@example.com', 145000.00, '1979-08-22', 'dr.abdul', 'drpass104'),
(8, 'Dr. Yasmin', 'Al-Mansour', 'Female', '050-200-8888', 'Dentistry', 'Night', 'yasmin.almansour@example.com', 125000.00, '1986-09-10', 'dr.yasmin', 'drpass105'),
(9, 'Dr. Tareq', 'Al-Saleh', 'Male', '050-200-9999', 'Ophthalmology', 'Day', 'tareq.alsaleh@example.com', 110000.00, '1988-10-17', 'dr.tareq', 'drpass106'),
(10, 'Dr. Rania', 'Al-Muqbil', 'Female', '050-200-0000', 'Anesthesia', 'Night', 'rania.almuqbil@example.com', 115000.00, '1991-11-24', 'dr.rania', 'drpass107'),
(11, 'Dr. Mohamed', 'Al-Harbi', 'Male', '050-200-1111', 'Cardiology', 'Day', 'saeed.alharbi@example.com', 150000.00, '1975-01-25', 'dr.mohamed', 'drpass000'),
(12, 'Dr. Ahmed', 'Al-Harbi', 'Male', '050-200-1111', 'Cardiology', 'Day', 'saeed.alharbi@example.com', 150000.00, '1975-01-25', 'dr.ahmed', 'drpass111'),
(13, 'Dr. Zain', 'Al-Harbi', 'Male', '050-200-1111', 'Cardiology', 'Day', 'saeed.alharbi@example.com', 150000.00, '1975-01-25', 'dr.zain', 'drpass222'),
(14, 'Dr. Ibrahim', 'Al-Harbi', 'Male', '050-200-1111', 'Cardiology', 'Day', 'saeed.alharbi@example.com', 150000.00, '1975-01-25', 'dr.ibrahim', 'drpass333'),
(15, 'Dr. Toka', 'Al-Harbi', 'Fmale', '050-200-1111', 'Cardiology', 'Day', 'saeed.alharbi@example.com', 150000.00, '1975-01-25', 'dr.toka', 'drpass444'),
(20, 'Dr. Fouzia', 'Al-Fahad', 'Female', '050-201-1111', 'Radiology', 'Day', 'zainab.alfahad@example.com', 140000.00, '1984-12-12', 'dr.fouzia', 'drpass108');



DELETE FROM `patient`; 

INSERT INTO `patient` 
(`Patient_ID`, `Fname`, `Lname`, `Gender`, `DOB`, `Phone_no`, `Email`, `Insurance`, `Insurance_ID`, `Username`, `Password`)
VALUES 
(1, 'Ali', 'Al-Shehri', 'Male', '1992-02-14', '050-300-1111', 'ali.alshehri@example.com', 'Bupa', 'BUPA123', 'ali_shehri', 'password1'),
(2, 'Noura', 'Al-Saud', 'Female', '1985-06-05', '050-300-2222', 'noura.alsaud@example.com', 'MedGulf', 'MEDGULF456', 'noura_saud', 'password2'),
(3, 'Fahad', 'Al-Farsi', 'Male', '1988-11-22', '050-300-3333', 'fahad.alfarsi@example.com', 'Tawuniya', 'TAWUNIYA789', 'fahad_farsi', 'password3'),
(4, 'Hala', 'Al-Harbi', 'Female', '1995-07-15', '050-300-4444', 'hala.alharbi@example.com', 'Bupa', 'BUPA101', 'hala_harbi', 'password4'),
(5, 'Saad', 'Al-Otaibi', 'Male', '1990-05-30', '050-300-5555', 'saad.otaibi@example.com', 'MedGulf', 'MEDGULF202', 'saad_otaibi', 'password5'),
(6, 'Layla', 'Al-Rashid', 'Female', '1987-03-10', '050-300-6666', 'layla.alrashid@example.com', 'Tawuniya', 'TAWUNIYA303', 'layla_rashid', 'password6'),
(7, 'Yasser', 'Al-Mutairi', 'Male', '1991-09-28', '050-300-7777', 'yasser.almutairi@example.com', 'Bupa', 'BUPA404', 'yasser_mutairi', 'password7'),
(8, 'Fatimah', 'Al-Ghamdi', 'Female', '1994-04-13', '050-300-8888', 'fatimah.alghamdi@example.com', 'MedGulf', 'MEDGULF505', 'fatimah_ghamdi', 'password8'),
(9, 'Sami', 'Al-Dosari', 'Male', '1989-08-07', '050-300-9999', 'sami.aldosari@example.com', 'Tawuniya', 'TAWUNIYA606', 'sami_dosari', 'password9'),
(10, 'Rania', 'Al-Khaled', 'Female', '1993-12-30', '050-300-0000', 'rania.alkhaled@example.com', 'Bupa', 'BUPA707', 'rania_khaled', 'password10'),
(20, 'Omar', 'Al-Shammari', 'Male', '1992-11-14', '050-301-1111', 'omar.alshammari@example.com', 'MedGulf', 'MEDGULF808', 'omar_shammari', 'password20');


INSERT INTO `appointment` 
(`Appointment_ID`, `Patient_ID`, `Doctor_ID`, `Appointment_Time_Date`, `Status`)
VALUES
(1, 1, 1, '2025-05-01 09:00:00', 'Completed'),
(2, 1, 1, '2025-05-02 10:30:00', 'Scheduled'),
(3, 3, 1, '2025-05-01 14:00:00', 'Completed'),
(4, 4, 2, '2025-05-03 11:15:00', 'Scheduled'),
(5, 1, 3, '2025-04-30 15:45:00', 'Completed'),
(6, 6, 3, '2025-05-04 08:30:00', 'Scheduled'),
(7, 2, 4, '2025-05-01 13:00:00', 'Canceled'),
(8, 8, 5, '2025-05-05 10:00:00', 'Scheduled'),
(9, 9, 5, '2025-04-29 09:45:00', 'Completed'),
(10,10,6, '2025-05-06 12:30:00','Scheduled'),
(11, 1, 3, '2025-05-08 09:00:00', 'Scheduled'),
(12, 3, 4, '2025-05-09 10:30:00', 'Scheduled'),
(13, 3, 2, '2025-05-06 14:00:00', 'Completed'),
(14, 4, 2, '2025-05-07 11:15:00', 'Scheduled'),
(15, 3, 1, '2025-05-08 15:45:00', 'Scheduled'),
(16, 6, 1, '2025-05-10 08:30:00', 'Scheduled'),
(17, 4, 2, '2025-05-15 09:00:00', 'Scheduled'), 
(18, 7, 3, '2025-05-07 13:00:00', 'Completed'),
(19, 8, 3, '2025-05-12 10:00:00', 'Canceled'),
(20, 9, 4, '2025-05-11 09:45:00', 'Scheduled');





INSERT INTO `prescription` 
(`Prescription_ID`, `Medicine_name`, `Quantity`, `Dosage`, `Issue_Date`, `Medication_Price`, `Appointment_ID`)
VALUES
(1, 'Amoxicillin', 20, '500mg twice a day', '2025-04-01', 5.00, 1),
(2, 'Ibuprofen', 15, '200mg every 6 hours', '2025-04-02', 3.75, 2),
(3, 'Paracetamol', 10, '500mg three times a day', '2025-04-03', 2.50, 3),
(4, 'Azithromycin', 5, '500mg once a day', '2025-04-04', 7.20, 4),
(5, 'Ciprofloxacin', 14, '250mg twice a day', '2025-04-05', 6.25, 5),
(6, 'Metformin', 30, '500mg twice a day', '2025-04-06', 4.40, 6),
(7, 'Omeprazole', 28, '20mg once a day before meals', '2025-04-07', 3.10, 7),
(8, 'Atorvastatin', 30, '10mg at bedtime', '2025-04-08', 4.60, 8),
(9, 'Lisinopril', 30, '10mg once a day', '2025-04-09', 2.90, 9),
(10, 'Aspirin', 30, '81mg once a day', '2025-04-10', 1.80, 10),
(11, 'Ciprofloxacin', 10, '500mg twice a day', '2024-12-15', 22.00, 1),
(12, 'Amoxicillin', 15, '250mg three times a day', '2024-12-15', 18.50, 1),
(13, 'Loratadine', 5, '10mg once daily', '2024-12-20', 8.25, 3),
(14, 'Cetirizine', 7, '5mg once daily', '2024-12-20', 6.75, 3),
(15, 'Vitamin B12', 20, '1000mcg daily', '2025-01-05', 12.00, 4),
(16, 'Iron Supplements', 30, '325mg once daily', '2025-01-05', 14.25, 4),
(17, 'Losartan', 30, '50mg once daily', '2025-01-10', 25.00, 2),
(18, 'Hydrochlorothiazide', 30, '12.5mg once daily', '2025-01-10', 20.00, 2),
(19, 'Metformin', 60, '500mg twice daily', '2025-01-15', 27.00, 6),
(20, 'Glipizide', 30, '5mg once daily', '2025-01-15', 23.50, 6);



INSERT INTO `patient_record` 
(`Patient_ID`, `Current_Medicine`, `Medical_History`, `Family_History`, `Diagnosis`)
VALUES
(1, 'Amlodipine, Metformin', 'Type 2 Diabetes, Hypertension', 'Father: Hypertension, Mother: Diabetes', 'Hypertension and early-stage diabetes'),
(2, 'Cetirizine', 'Seasonal Allergies', 'Mother: Asthma', 'Allergic Rhinitis'),
(3, 'None', 'Appendectomy in 2020', 'No significant history', 'Healthy, post-appendectomy'),
(4, 'Omeprazole', 'GERD, mild asthma', 'Father: Asthma, Sister: Eczema', 'Gastroesophageal Reflux Disease'),
(5, 'Lisinopril', 'Hypertension, High Cholesterol', 'Father: Heart disease', 'Stage 1 Hypertension'),
(6, 'Insulin, Glipizide', 'Diabetes Mellitus Type 2', 'Mother: Diabetes', 'Diabetes Type 2 with insulin resistance'),
(7, 'None', 'No prior issues', 'No significant history', 'Routine checkup – no current illness'),
(8, 'Fluticasone Nasal Spray', 'Chronic sinusitis', 'Mother: Allergies', 'Sinusitis with allergic component'),
(9, 'Albuterol Inhaler', 'Mild Asthma', 'Father: Asthma, Grandmother: COPD', 'Intermittent Asthma'),
(10, 'Sertraline', 'Depression since 2022', 'Mother: Anxiety', 'Major Depressive Disorder');





INSERT INTO `patient_issues_prescription` (`Patient_ID`, `Prescription_ID`) VALUES
(1, 1),
(1, 2),
(2, 3),
(2, 4),
(3, 5),
(3, 6),
(4, 7),
(4, 8),
(5, 9),
(5, 10),
(6, 11),
(6, 12),
(7, 13),
(7, 14),
(8, 15),
(8, 16),
(9, 17),
(9, 18),
(10, 19),
(10, 20);


INSERT INTO `patient_pays_bill` (`Patient_ID`, `Bill_ID`) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5),
(6, 6),
(7, 7),
(8, 8),
(9, 9),
(10, 10);



INSERT INTO `doctor_views_patientrecord` (`Doctor_ID`, `Patient_ID`) VALUES
(1, 1),
(1, 2),
(1, 3),
(2, 3),
(2, 4),
(2, 5),
(3, 5),
(3, 6),
(3, 7),
(4, 7),
(4, 8),
(4, 9),
(5, 9),
(5, 10),
(5, 1);

INSERT INTO `doctor_updates_patientrecord` (`Doctor_ID`, `Patient_ID`) VALUES
(1, 1),
(1, 2),
(2, 3),
(2, 4),
(3, 5),
(3, 6),
(4, 7),
(4, 8),
(5, 9),
(5, 10);
