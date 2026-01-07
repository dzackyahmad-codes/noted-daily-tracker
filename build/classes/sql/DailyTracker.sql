-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Dec 04, 2024 at 05:55 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `DailyTracker`
--

-- --------------------------------------------------------

--
-- Table structure for table `Biodata`
--

CREATE TABLE `Biodata` (
  `id_biodata` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `no_telp` varchar(15) NOT NULL,
  `alamat` text NOT NULL,
  `nama` varchar(255) NOT NULL,
  `jenis_kelamin` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `Biodata`
--

INSERT INTO `Biodata` (`id_biodata`, `id_user`, `no_telp`, `alamat`, `nama`, `jenis_kelamin`) VALUES
(3, 16, '0895413967160', 'Kamper Indah', 'Jekik', 'Male'),
(5, 18, '', '', '', ''),
(6, 19, '0898989898', 'Wangsa', 'Ateng', 'Female');

-- --------------------------------------------------------

--
-- Table structure for table `Note`
--

CREATE TABLE `Note` (
  `id_note` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `judul` varchar(255) NOT NULL,
  `isi` text NOT NULL,
  `tanggal_dibuat` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `Note`
--

INSERT INTO `Note` (`id_note`, `id_user`, `judul`, `isi`, `tanggal_dibuat`) VALUES
(9, 16, 'Anggota Tubuh', 'Tanganku ada ', '2024-12-04'),
(10, 16, 'Baju', 'bajuku ada lima', '2024-12-04'),
(11, 16, 'Judul Jelas!', 'dansa', '2024-12-04');

-- --------------------------------------------------------

--
-- Table structure for table `Pengeluaran`
--

CREATE TABLE `Pengeluaran` (
  `id_pengeluaran` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `tanggal_pengeluaran` date NOT NULL,
  `kategori` varchar(255) NOT NULL,
  `nama_pengeluaran` varchar(255) NOT NULL,
  `jumlah_pengeluaran` int(11) NOT NULL,
  `harga_satuan` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `Pengeluaran`
--

INSERT INTO `Pengeluaran` (`id_pengeluaran`, `id_user`, `tanggal_pengeluaran`, `kategori`, `nama_pengeluaran`, `jumlah_pengeluaran`, `harga_satuan`) VALUES
(5, 16, '2024-12-05', 'Peralatan', 'Pensil', 10, 4000.00),
(7, 16, '2024-12-13', 'Makanan', 'Bakso', 10, 5000.00),
(8, 19, '2024-12-13', 'Makanan', 'Sate', 4, 15000.00),
(9, 16, '2024-12-06', 'Minuman', 'Jus', 5, 5000.00);

-- --------------------------------------------------------

--
-- Table structure for table `to_do`
--

CREATE TABLE `to_do` (
  `id_to_do` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `tugas` varchar(255) NOT NULL,
  `deadline` date NOT NULL,
  `status` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `to_do`
--

INSERT INTO `to_do` (`id_to_do`, `id_user`, `tugas`, `deadline`, `status`) VALUES
(13, 16, 'Metode Numerik', '2024-12-20', 'Complete'),
(18, 16, 'Gunung', '2024-12-19', 'Incomplete'),
(19, 16, 'Sugar Day', '2024-12-06', 'On-Progress'),
(21, 16, 'ABC', '2024-12-27', 'Complete'),
(24, 16, 'Yang Jelas', '2024-12-13', 'Complete');

-- --------------------------------------------------------

--
-- Table structure for table `User`
--

CREATE TABLE `User` (
  `id_user` int(11) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `User`
--

INSERT INTO `User` (`id_user`, `username`, `password`, `email`) VALUES
(16, 'otwcumlaude', '5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8', 'arvinzaki14@gmail.com'),
(18, 'otwasiks', '5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8', 'ananghari1@gmail.com'),
(19, 'otwasik', '5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8', 'asikinaja@gmail.com');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `Biodata`
--
ALTER TABLE `Biodata`
  ADD PRIMARY KEY (`id_biodata`),
  ADD KEY `id_user` (`id_user`);

--
-- Indexes for table `Note`
--
ALTER TABLE `Note`
  ADD PRIMARY KEY (`id_note`),
  ADD KEY `id_user` (`id_user`);

--
-- Indexes for table `Pengeluaran`
--
ALTER TABLE `Pengeluaran`
  ADD PRIMARY KEY (`id_pengeluaran`),
  ADD KEY `id_user` (`id_user`);

--
-- Indexes for table `to_do`
--
ALTER TABLE `to_do`
  ADD PRIMARY KEY (`id_to_do`),
  ADD KEY `FK_user_id` (`id_user`);

--
-- Indexes for table `User`
--
ALTER TABLE `User`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `Biodata`
--
ALTER TABLE `Biodata`
  MODIFY `id_biodata` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `Note`
--
ALTER TABLE `Note`
  MODIFY `id_note` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `Pengeluaran`
--
ALTER TABLE `Pengeluaran`
  MODIFY `id_pengeluaran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `to_do`
--
ALTER TABLE `to_do`
  MODIFY `id_to_do` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- AUTO_INCREMENT for table `User`
--
ALTER TABLE `User`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `Biodata`
--
ALTER TABLE `Biodata`
  ADD CONSTRAINT `biodata_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `User` (`id_user`);

--
-- Constraints for table `Note`
--
ALTER TABLE `Note`
  ADD CONSTRAINT `note_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `User` (`id_user`);

--
-- Constraints for table `Pengeluaran`
--
ALTER TABLE `Pengeluaran`
  ADD CONSTRAINT `pengeluaran_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `User` (`id_user`);

--
-- Constraints for table `to_do`
--
ALTER TABLE `to_do`
  ADD CONSTRAINT `FK_user_id` FOREIGN KEY (`id_user`) REFERENCES `User` (`id_user`),
  ADD CONSTRAINT `to_do_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `User` (`id_user`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
