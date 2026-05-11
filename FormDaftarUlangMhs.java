import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class FormDaftarUlangMhs extends JFrame {
    JLabel labelNama = new JLabel("Nama Lengkap");
    JLabel labelTanggal = new JLabel("Tanggal Lahir");
    JLabel labelPendaftaran = new JLabel("Nomor Pendaftaran");
    JLabel labelTelepon = new JLabel("No. Telp");
    JLabel labelAlamat = new JLabel("Alamat");
    JLabel labelEmail = new JLabel("E-mail");

    JTextField teksNama = new JTextField();
    JTextField teksTanggal = new JTextField();
    JTextField teksPendaftaran = new JTextField();
    JTextField teksTelepon = new JTextField();
    JTextField teksEmail = new JTextField();

    JTextArea teksAreaAlamat = new JTextArea();
    JButton tombolSubmit = new JButton("Submit");

    public FormDaftarUlangMhs() {
        setTitle("Form Daftar Ulang");
        setSize(450, 400);
        setLocation(300, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void KomponenVisual() {
        getContentPane().setLayout(null);
        getContentPane().add(labelNama);
        labelNama.setBounds(30, 30, 150, 20);
        getContentPane().add(teksNama);
        teksNama.setBounds(180, 30, 200, 20);
        getContentPane().add(labelTanggal);
        labelTanggal.setBounds(30, 60, 150, 20);
        getContentPane().add(teksTanggal);
        teksTanggal.setBounds(180, 60, 200, 20);
        getContentPane().add(labelPendaftaran);
        labelPendaftaran.setBounds(30, 90, 150, 20);
        getContentPane().add(teksPendaftaran);
        teksPendaftaran.setBounds(180, 90, 200, 20);
        getContentPane().add(labelTelepon);
        labelTelepon.setBounds(30, 120, 150, 20);
        getContentPane().add(teksTelepon);
        teksTelepon.setBounds(180, 120, 200, 20);
        getContentPane().add(labelAlamat);
        labelAlamat.setBounds(30, 150, 150, 20);
        getContentPane().add(teksAreaAlamat);
        teksAreaAlamat.setBounds(180, 150, 200, 60);
        getContentPane().add(labelEmail);
        labelEmail.setBounds(30, 230, 150, 20);
        getContentPane().add(teksEmail);
        teksEmail.setBounds(180, 230, 200, 20);
        getContentPane().add(tombolSubmit);
        tombolSubmit.setBounds(300, 280, 80, 25);
        setVisible(true);
    }

    public void Aksi() {
        tombolSubmit.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                if (teksNama.getText().isEmpty()
                        || teksTanggal.getText().isEmpty()
                        || teksPendaftaran.getText().isEmpty()
                        || teksTelepon.getText().isEmpty()
                        || teksAreaAlamat.getText().isEmpty()
                        || teksEmail.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null, "Semua kolom harus diisi!");
                } else {
                    int jawaban = JOptionPane.showConfirmDialog(null, "Apakah anda yakin data yang Anda isi sudah benar?","Konfirmasi", JOptionPane.OK_CANCEL_OPTION);
                    if (jawaban == JOptionPane.OK_OPTION) {
                        JFrame dataMahasiswa = new JFrame("Data Mahasiswa");
                        dataMahasiswa.setSize(400, 300);
                        dataMahasiswa.setLocation(500, 200);

                        JTextArea tampilkanIsi = new JTextArea();
                        tampilkanIsi.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));
                        tampilkanIsi.setText(
                            "===========Data Mahasiswa===========\n"
                                + "Nama            : " + teksNama.getText() + "\n"
                                + "Tanggal Lahir   : " + teksTanggal.getText() + "\n"
                                + "No.Pendaftaran  : " + teksPendaftaran.getText() + "\n"
                                + "No.Telp         : " + teksTelepon.getText() + "\n"
                                + "Alamat          : " + teksAreaAlamat.getText() + "\n"
                                + "E-mail          : " + teksEmail.getText()
                        );

                        tampilkanIsi.setEditable(false);
                        dataMahasiswa.add(tampilkanIsi);
                        dataMahasiswa.setVisible(true);
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        FormDaftarUlangMhs f = new FormDaftarUlangMhs();
        f.KomponenVisual();
        f.Aksi();
    }
}