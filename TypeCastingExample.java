
public class TypeCastingExample 
{
    public static void main(String[] args) 
    {
        // Encrypting the grade
        char grade = 'B';
        char encryptedGrade = (char)(grade + 8);
        System.out.println("Encrypted Grade: " + encryptedGrade);

        // Decrypting the grade
        char decryptedGrade = (char)(encryptedGrade - 8);
        System.out.println("Decrypted Grade: " + decryptedGrade);
    }
}

