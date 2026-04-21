package string;

public class Demo1 {

    public static void main(String[] args){

        // String str1 = "Omm"; //If string is an object then how do we create a reference variable without using new keyword

        // String str2 = new String();// This is how you declare a string

        // String str3 = new String("Prakash");
        // System.out.println(str3);
        // System.out.println(str3.hashCode()); // refer to Demo1.txt
        // System.out.println(str3.charAt(1));
        // String concatinated = str1.concat(str3); // concat returns a new String, not in place operator
        // System.out.println(concatinated);
        // str1 = "om"; // In this case, we are creating a new string named "om" and str1 now points to this new String, We are not modifying "Omm"
        // String is immutable, we are creating new value and changing the pointer
        // System.out.println(str1);

        // String str4 = "Singh";
        // String str5 = "Singh"; // str5 and str4 points to the same value of StringConstantPool, StringConstantPool keeps String unique

        // System.out.println(str4 == str5); // compares addresses of pointing value from StringConstantPool
        // System.out.println(str4.equals(str5)); // compares actual value

        // There is an option to modify the literal value, but not with String class, String objects are immutable 
        // We can use StringBuffer or StringBuilder which are mutable, Thread safe

        // StringBuffer sb1 = "Test"; // This will throw Error as incompatible types: String cannot be converted to StringBuffer
        // StringBuffer sb1 = new StringBuffer();
        // System.out.println(sb1.length());// 0, actual Characters present
        // System.out.println(sb1.capacity()); // 16, initially it provides 16 Character buffer size
        
        // StringBuffer sb2 = new StringBuffer("Test");
        // System.out.println(sb2.length());// 4, actual Characters Present
        // System.out.println(sb2.capacity()); // 20, extra 16 Char buffer capacity + length of current literal

        // Why it gives extr capacity ? 
        // As StringBuffer is mutable it needs to have continious memory in heap in order to change the modified value
        // else it needs to relocate the entire value to new heap location, to reduce the relocation issue
        // it provided extra space before hand, reserving for future modification

        StringBuffer sb3 = new StringBuffer("Test two");
        // String str6 = sb3.toString();// need toString() method to convert from StringBuffer to String
        // System.out.println(str6);
        // sb3.deleteCharAt(7); // Now we can modify the literal value inplace
        // System.out.println(sb3);

        // sb3.append("new literal");
        // System.out.println(sb3);

        // sb3.insert(7, " "); // (index, sequence)
        // System.out.println(sb3);

        System.out.println(sb3.capacity());
        System.out.println(sb3.length());
        sb3.setLength(30);
        System.out.println(sb3.capacity());
        System.out.println(sb3.length());
        // check Demo1.txt

        sb3.ensureCapacity(100); // ensures minimum capacity of 100
        System.out.println(sb3.capacity());

    }
}