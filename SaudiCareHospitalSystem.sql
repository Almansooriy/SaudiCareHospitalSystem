-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 01, 2025 at 11:08 AM
-- Server version: 10.4.27-MariaDB
-- PHP Version: 8.2.0

CREATE DATABASE IF NOT EXISTS SaudiCareHospitalSystem;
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
CREATE DATABASE IF NOT EXISTS SaudiCareHospitalSystem;
USE SaudiCareHospitalSystem;
CREATE TABLE `account` (
  `Account_No` int(11) NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(255) NOT NULL,
  `Admin_ID` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `account`
--

INSERT INTO `account` (`Account_No`, `Username`, `Password`, `Admin_ID`) VALUES
(1, 'layla.salem', 'admin#1001', 1),
(2, 'mohammed.sh', 'admin#1002', 2),
(3, 'amal.dossari', 'admin#1003', 3),
(4, 'saad.rashid', 'admin#1004', 4);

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

INSERT INTO `administrator` (`Admin_ID`, `Fname`, `Lname`, `AdGender`, `AdPhone_no`, `AdBDate`, `AdEmail`, `AdName`, `Department`, `Salary`) VALUES
(1, 'Layla', 'Al-Salem', 'F', '056-789-1234', '1977-04-12', 'layla.s@gmail.com', 'LaylaS', 'HR', '18000.00'),
(2, 'Mohammed', 'Al-Shammari', 'M', '055-321-9876', '1975-12-01', 'mohammed.sh@outlook.com', 'MohdSH', 'Finance', '19000.00'),
(3, 'Amal', 'Al-Dossari', 'F', '054-654-7890', '1982-02-24', 'amal.d@gmail.com', 'AmalD', 'IT', '20000.00'),
(4, 'Saad', 'Al-Rashid', 'M', '053-432-5678', '1979-07-19', 'saad.r@outlook.com', 'SaadR', 'Administration', '21000.00');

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

INSERT INTO `appointment` (`Appointment_ID`, `Patient_ID`, `Doctor_ID`, `Appointment_Time_Date`, `Status`) VALUES
(1, 7, 1, '2025-05-01 12:30:00', 'Cancelled'),
(2, 2, 2, '2025-03-11 10:30:00', 'Cancelled'),
(3, 3, 3, '2025-03-12 11:30:00', 'Scheduled'),
(4, 4, 4, '2025-03-13 15:00:00', 'Scheduled'),
(5, 5, 5, '2025-03-14 13:30:00', 'Scheduled'),
(6, 6, 6, '2025-03-15 14:00:00', 'Scheduled'),
(7, 19, 6, '2025-04-30 10:00:00', 'Scheduled'),
(9, 19, 2, '2025-05-01 10:17:00', 'Cancelled'),
(10, 2, 1, '2025-04-30 17:30:00', 'Completed'),
(11, 20, 4, '2025-06-05 11:30:00', 'Scheduled'),
(12, 22, 1, '2025-04-30 01:00:00', 'Completed'),
(13, 19, 1, '2025-05-01 04:00:00', 'Scheduled');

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

INSERT INTO `bill` (`Bill_ID`, `Patient_ID`, `Status`, `Amount`, `Payment_Method`, `Bill_Date`, `Payment_Date`, `Cardholder_Name`, `Card_Number`, `Expiration_Date`, `CVV`) VALUES
(1, 19, 'Paid', '28.80', 'Credit Card', '2025-04-30', '2025-04-30', 'mohamed', '9874563218520', '26/07', '000'),
(2, 19, 'Pending', '28.80', NULL, '2025-04-30', NULL, NULL, NULL, NULL, NULL),
(3, 20, 'Paid', '0.00', 'Credit Card', '2025-04-30', '2025-04-30', 'hgnbv', '5263059263', '32/05', '017'),
(4, 2, 'Paid', '1597.20', 'Credit Card', '2025-04-30', '2025-04-30', 'mariam', '9528525263', '29/03', '123'),
(5, 2, 'Pending', '1597.20', NULL, '2025-04-30', NULL, NULL, NULL, NULL, NULL),
(6, 20, 'Pending', '115.00', NULL, '2025-04-30', NULL, NULL, NULL, NULL, NULL),
(7, 22, 'Pending', '0.00', NULL, '2025-04-30', NULL, NULL, NULL, NULL, NULL);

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

INSERT INTO `doctor` (`Doctor_ID`, `Fname`, `Lname`, `Gender`, `Phone_no`, `Specialization`, `Work_Shift`, `Email`, `Salary`, `B_Date`, `Username`, `Password`) VALUES
(1, 'Sarah', 'Al-Qahtani', 'F', '056-765-4321', 'Cardiology', 'Morning', 'sarah.q@gmail.com', '25000.00', '1980-05-15', 'Sarah', '123456'),
(2, 'Hassan', 'Al-Fars', 'M', '055-123-4567', 'Neurology', 'Evening', 'hassan.f@outlook.com', '27000.00', '1975-08-22', 'Hassan', '654321'),
(3, 'Mona', 'Al-Harbi', 'F', '054-987-6543', 'Pediatrics', 'Morning', 'mona.h@gmail.com', '1000.00', '1985-03-09', 'Mona', '654123'),
(4, 'Fahad', 'Al-Subaie', 'M', '053-111-2222', 'Dermatology', 'Night', 'fahad.s@outlook.com', '26000.00', '1982-11-30', 'Fahad', '000000'),
(5, 'Noura', 'Al-Otaibi', 'F', '052-444-5555', 'Orthopedics', 'Evening', 'noura.o@gmail.com', '25500.00', '1978-01-17', 'Noura', '111111'),
(6, 'Abdullah', 'Al-Ghamdi', 'M', '058-333-6666', 'Radiology', 'Morning', 'abdullah.g@outlook.com', '26500.00', '1981-09-14', 'Abdullah', '963852');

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

INSERT INTO `doctor_updates_patientrecord` (`Doctor_ID`, `Patient_ID`) VALUES
(1, 1),
(3, 3),
(4, 4),
(5, 5);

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

INSERT INTO `doctor_views_patientrecord` (`Doctor_ID`, `Patient_ID`) VALUES
(1, 1),
(3, 3),
(4, 4),
(5, 5);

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

INSERT INTO `patient` (`Patient_ID`, `Fname`, `Lname`, `Gender`, `DOB`, `Phone_no`, `Email`, `Insurance`, `Insurance_ID`, `Username`, `Password`) VALUES
(1, 'Ahlam', 'Al-Balushi', 'F', '2002-09-02', '056-658-2889', 'Lolo500@gmail.com', 'UCA', '10H9X20O2', 'Ahlam', '987456'),
(2, 'Mariam', 'Al-Ghaib', 'F', '2000-12-23', '055-064-6893', 'Mimi230@gmail.com', 'Walaa', 'KM70EPNJU', 'Mariam', '85207410'),
(3, 'Rayan', 'Al-Kelaifi', 'M', '2001-07-02', '054-459-6655', 'RayX80@outlook.com', 'SAICO', 'L89MTHBN0', 'Rayan', '000000'),
(4, 'Muhrah', 'Tamimi', 'F', '1990-11-22', '055-343-6146', 'Muhrah99@gmail.com', 'Saudi Enaya', 'RZBVC0SEK', 'Muhrah', '8520978'),
(5, 'Rashid', 'Al-Zamil', 'M', '2015-05-16', '050-560-5842', 'Ra7mil@outlook.com', 'SAICO', '9LQWYDENX', 'Rashid', '57957652'),
(6, 'Fares', 'Al-Fahad', 'M', '2019-04-19', '058-112-5488', 'Frs1981@gmail.om', 'Amana', '1HE5DMBWJ', 'Fares', '579754'),
(7, 'Jamal', 'Ben Laden', 'M', '1987-11-20', '053-097-3928', 'Jml45x@gmail.com', 'Salama', '7UO5ERZIM', 'Jamal', '578000'),
(8, 'Yaqeen', 'Majidi', 'F', '2003-08-11', '054-365-3230', 'Yadi2003@Outlook.com', 'Salama', '0YXQ8PZFT', 'Yaqeen', '098570'),
(9, 'Fatin', 'Al-Sheikh', 'F', '1991-06-27', '057-166-9079', 'FatinSH@hotmail.com', 'SAICO', 'LX02BYJ6M', 'Fatin', '576505'),
(10, 'Ahlam', 'Al-Balushi', 'F', '2002-09-02', '056-658-2889', 'Lolo500@gmail.com', 'UCA', '10H9X20O2', '', ''),
(11, 'Mariam', 'Al-Ghaib', 'F', '2000-12-23', '055-064-6893', 'Mimi230@gmail.com', 'Walaa', 'KM70EPNJU', '', ''),
(12, 'Rayan', 'Al-Kelaifi', 'M', '2001-07-02', '054-459-6655', 'RayX80@outlook.com', 'SAICO', 'L89MTHBN0', '', ''),
(13, 'Muhrah', 'Tamimi', 'F', '1990-11-22', '055-343-6146', 'Muhrah99@gmail.com', 'Saudi Enaya', 'RZBVC0SEK', '', ''),
(14, 'Rashid', 'Al-Zamil', 'M', '2015-05-16', '050-560-5842', 'Ra7mil@outlook.com', 'SAICO', '9LQWYDENX', '', ''),
(15, 'Fares', 'Al-Fahad', 'M', '2019-04-19', '058-112-5488', 'Frs1981@gmail.om', 'Amana', '1HE5DMBWJ', '', ''),
(16, 'Jamal', 'Ben Laden', 'M', '1987-11-20', '053-097-3928', 'Jml45x@gmail.com', 'Salama', '7UO5ERZIM', '', ''),
(17, 'Yaqeen', 'Majidi', 'F', '2003-08-11', '054-365-3230', 'Yadi2003@Outlook.com', 'Salama', '0YXQ8PZFT', '', ''),
(18, 'Fatin', 'Al-Sheikh', 'F', '1991-06-27', '057-166-9079', 'FatinSH@hotmail.com', 'SAICO', 'LX02BYJ6M', '', ''),
(19, 'gf', 'gf', 'dfg', '2003-08-11', '056-658-2889', 'Lolo500@gmail.com', '', '', 'mohamed', '0000'),
(20, 'mohamed', 'ALI', 'MALE', '1662-05-01', '010109875123', 'MOHAMED@gmail.com', '', '', 'Ahmed', '123456'),
(21, 'mostafa', 'ali', 'male', '2025-10-11', '0101085369875', 'mostafa@gmail.com', 'mostafa', '3210', 'mostafaali', '98526152'),
(22, 'mahmoud', 'hegazy', 'male', '1999-05-03', '9525265252', 'mahmoud@gmai.com', 'mahmoud', '9525623', 'Mahegazy', '96300');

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

INSERT INTO `patient_issues_prescription` (`Patient_ID`, `Prescription_ID`) VALUES
(1, 1),
(2, 2),
(2, 7),
(2, 8),
(2, 9),
(2, 10),
(3, 3),
(4, 4),
(5, 5),
(9, 6),
(19, 13),
(20, 11),
(22, 12);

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

INSERT INTO `patient_pays_bill` (`Patient_ID`, `Bill_ID`) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5);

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

INSERT INTO `patient_record` (`Patient_ID`, `Current_Medicine`, `Medical_History`, `Family_History`, `Diagnosis`) VALUES
(1, 'Lisinopril', 'Hypertensio', 'Hypertension', 'High BP'),
(2, 'Metformin', 'Diabetes', 'Diabetes', 'Type 3 Diabetes'),
(3, 'Atorvastatin', 'High Cholesterol', 'Heart Disease', 'High Cholesterol'),
(4, 'Albuterol', 'Asthma', 'Asthma', 'Asthma Attack'),
(5, 'Naproxen', 'Arthritis', 'Arthritis', 'Joint Pain'),
(6, 'Hydrocortisone', 'Eczema', 'Skin Conditions', 'Skin Irritation'),
(7, 'Besifloxacin', 'COVID-19', 'None', 'Eye infection'),
(8, 'Amoxicillin', 'None', 'Stomach Cancer', 'H.Pylori'),
(9, 'Iron Tablets', 'Anemia', 'Anemia', 'Anemia'),
(20, 'gsdfgsdfg', 'uhbjklm', 'gbfvd', '000000000,hijklm,fd');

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
-- Dumping data for table `prescription`
--

INSERT INTO `prescription` (`Prescription_ID`, `Medicine_name`, `Quantity`, `Dosage`, `Issue_Date`, `Medication_Price`, `Appointment_ID`) VALUES
(1, 'Paracetamol', 30, '500mg twice a day', '2025-03-10', '50.00', 1),
(2, 'Ibuprofen', 20, '400mg after meals', '2025-03-12', '75.00', 5),
(3, 'Antibiotic X', 15, '1 tablet daily', '2025-03-14', '100.00', 2),
(4, 'Vitamin D', 60, '1000 IU daily', '2025-03-18', '80.00', 1),
(5, 'Cough Syrup', 1, '10ml thrice daily', '2025-03-08', '25.00', 1),
(6, 'Azithromycin', 2, '2 table per day', '2025-04-30', '14.40', 9),
(7, 'Azithromycin', 3, '10ml twice per day ', '2025-04-30', '21.60', 6),
(8, 'Aspirin', 3, '2 tables per week', '2025-04-30', '5.40', 2),
(9, 'Metformin', 3, '3 time per day', '2025-04-30', '13.20', 2),
(10, 'Atorvastatin', 3, '4 tables per day every 6 hours', '2025-04-30', '13.80', 10),
(11, 'Atorvastatin', 5, '2 tables per day ', '2025-04-30', '23.00', 11),
(12, 'Amoxicillin', 2, 'efsd', '2025-04-30', '10.00', 12),
(13, 'Amoxicillin', 5, 're', '2025-05-01', '25.00', 7);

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
