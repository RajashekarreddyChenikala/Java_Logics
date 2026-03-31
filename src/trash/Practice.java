package trash;

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "programming";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // check if character already exists in result
            boolean found = false;
            for (int j = 0; j < result.length(); j++) {
                if (result.charAt(j) == c) {
                    found = true;
                    break;
                }
            }

            // if not found, add to result
            if (!found) {
                result += c;
            }
        }

        System.out.println("Original: " + str);
        System.out.println("Without duplicates: " + result);


	}

}
