import java.util.regex.*;
import java.io.*;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/**
- Example Java code to use regular expression
 */
public class cruz3rx_adul2roRegEx {

        // TASKS 3 & 4 Map to store unique email addresses and their frequencies
        private Map<String, Integer> emailCounts = new HashMap<String, Integer>();

        //
        // 1. The local-part of an email address must not exceed 64 characters
        // 2. The domain part of an email address must not exceed 255 characters 
        // 3. The total length of an email address must not exceed 254 characters
        //
        public boolean isLengthValid (String inEmailAddress) {
                boolean result = true;

                int pos = inEmailAddress.indexOf('@');
                if (pos < 0) return false;

                String localuserName = inEmailAddress.substring (0, pos);
                String domainPart = inEmailAddress.substring (pos+1);
                int len1 = localuserName.length();
                int len2 = domainPart.length();
                if (len1 > 64) return false;
                if (len2 > 255) return false;
                if (len1 + len2 > 254) return false;
                return true;
        }

        public void testIsLengthValid () {
                String emailAddress1 = "wangxx@jmu.edu";
                boolean result1 = isLengthValid (emailAddress1);

                String emailAddress2 = "786762D781A7FF4FAC9060892B4044880360B6E00F@CLNTINET08";
                boolean result2 = isLengthValid (emailAddress2);
                System.out.println ("Is " + emailAddress1 + " valid? " + result1);
                System.out.println ("Is " + emailAddress2 + " valid? " + result2);
        }

	public int search (String inPatternString, String inText) {
		Pattern r = Pattern.compile (inPatternString, Pattern.CASE_INSENSITIVE);
		Matcher m = r.matcher (inText);
		int totalCount = 0;

		// System.out.println (System.getProperty("line.separator") + "PATTERN is " + inPatternString + "\tTEXT is " + inText);
		while (m.find()) { // while
			int startIndex = m.start();
			int endIndex = m.end();

			// [COMMENTED OUT FOR SUBMISSION SCREENSHOT] Printing every match floods the terminal on 33,727 emails
			// System.out.println ("Pattern is found: start = " + startIndex + ", end = " + endIndex);
			String str0 = m.group (0);
			// System.out.println ("Group 0 = " + str0);

			//
			// Check https://docs.oracle.com/javase/tutorial/essential/regex/groups.html
			// https://docs.oracle.com/javase/7/docs/api/java/util/regex/Matcher.html
			//
			// String str1 = m.group (1);
			// System.out.println ("Group 1 = " + str1);
			//

			// TASK 1 BONUS Group 1 = local-part without comments, Group 2 = domain
			String normalizedEmail = m.group(1) + "@" + m.group(2);

			if (isLengthValid (normalizedEmail)) {
				totalCount++;

				// TASKS 3 & 4 Count frequency of each unique email address
				Integer count = emailCounts.get(normalizedEmail);
				if (count == null) {
					emailCounts.put(normalizedEmail, 1);
				} else {
					emailCounts.put(normalizedEmail, count + 1);
				}
			}
		}

		// System.out.println ("Total matched = " + totalCount);
		return totalCount;
	}

	public String loadFile (String inFilename) throws Exception {
		StringBuffer sb = new StringBuffer (); // hillary-clinton-emails-august-31-release_djvu_copy.txt

		File file = new File(inFilename);
		BufferedReader br = new BufferedReader(new FileReader(file)); 
  
		String st; 
		while ((st = br.readLine()) != null) {
			// System.out.println(st); 
			sb.append (st.toLowerCase());
			sb.append (System.getProperty("line.separator"));
		} 

		return sb.toString();
	}

	// TASK 4 Sort the frequency map in descending order by value
	public Map<String, Integer> sortByFrequencyDescending () {
		List<Entry<String, Integer>> list = new LinkedList<Entry<String, Integer>>(emailCounts.entrySet());
		Collections.sort(list, new Comparator<Entry<String, Integer>>() {
				public int compare(Entry<String, Integer> o1, Entry<String, Integer> o2) {
						int cmp = o2.getValue().compareTo(o1.getValue());
						return (cmp != 0) ? cmp : o1.getKey().compareTo(o2.getKey());
				}
		});

		Map<String, Integer> sortedMap = new LinkedHashMap<String, Integer>();
		for (Entry<String, Integer> entry : list) {
				sortedMap.put(entry.getKey(), entry.getValue());
		}
		return sortedMap;
	}

	// TASKS 3(b) & 4(b) Write the two required output text files
	public void writeOutputFiles (Map<String, Integer> sortedMap) throws IOException {
		// Task 3(b): Unique email addresses file
		PrintWriter uniqueWriter = new PrintWriter(new FileWriter("cruz3rx_adul2ro_all_emailaddresses.txt"));
		for (String email : emailCounts.keySet()) {
				uniqueWriter.println(email);
		}
		uniqueWriter.close();

		// Task 4(b): Sorted email addresses and frequencies file
		PrintWriter sortedWriter = new PrintWriter(new FileWriter("cruz3rx_adul2ro_sorted_emailaddresses.txt"));
		for (Entry<String, Integer> entry : sortedMap.entrySet()) {
				sortedWriter.println(entry.getKey() + " " + entry.getValue());
		}
		sortedWriter.close();
	}

	//
	// TODO: Refer to the project document for the exact printout requirements
	//
	public static void main (String args[]) {
		try {
			cruz3rx_adul2roRegEx djre = new cruz3rx_adul2roRegEx ();

			// TASK 1 (a) & (d) Local-part regex (Rules 1-4 + Bonus Rules 5 & 6)
			String allowed = "a-z0-9!#$%&*+/=?^_`{|}~\\-";
			String unquotedLocal = "[" + allowed + "]+(?:\\.[" + allowed + "]+)*";
			String quotedLocal = "\"(?:[" + allowed + ". (),:;<>@\\[\\]]|\\\\[\"\\\\])+\"";
			String comment = "(?:\\([^()\\r\\n]*\\))?";
			String pattern4_localuser_variant = "(?<![" + allowed + ".])" + comment + "(" + unquotedLocal + "|" + quotedLocal + ")" + comment;

			// TASK 1 (b) Domain-part regex (Rules 1 & 2)
			String label = "[a-z0-9](?:[a-z0-9-]*[a-z0-9])?";
			String domainName = label + "(?:\\." + label + ")*";
			String octet = "(?:25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])";
			String ipDomain = "\\[(?:" + octet + "\\.){3}" + octet + "\\]";
			String pattern4_domain = "(" + domainName + "|" + ipDomain + ")(?![a-z0-9.-])";

			String pattern5 = pattern4_localuser_variant + "@" + pattern4_domain;

			if (args.length == 0) {
				System.out.println ("Use java cruz3rx_adul2ro FILE");
				return;
			}

			String text2 = djre.loadFile(args[0]);

			// TASK 1 Print regex and detailed explanation
			System.out.println ("Task 1:");
			System.out.println ("My regular expression is " + pattern5);
			System.out.println ("My regular expression works as follows: the FIRST part, " + pattern4_localuser_variant +
				", specifies the local-part using a negative lookbehind (?<![" + allowed + ".]) to reject leading/consecutive dots, " +
				"optional parenthesized comments at either end, and Group 1 matching either an unquoted local-part (allowed characters separated by single dots) " +
				"or a fully quoted local-part (allowing spaces, special characters, and escaped quotes/backslashes); " +
				"the '@' matches the literal separator; " +
				"the SECOND part, " + pattern4_domain + ", specifies the domain in Group 2 as either dot-separated alphanumeric labels (hyphens allowed only in the middle) " +
				"or a bracketed IPv4 address, followed by a negative lookahead (?![a-z0-9.-]) to prevent matching prefixes of invalid domains.");

			// TASK 2 Total email count
			int totalCount = djre.search (pattern5, text2); // pattern5
			System.out.println ("\nTask 2 - The total # of email addresses is " + totalCount);

			// TASK 3(a) Unique email count
			System.out.println ("\nTask 3 - The total # of unique email addresses is " + djre.emailCounts.size());

			// TASK 4(a) Top 10 email addresses sorted by frequency descending
			Map<String, Integer> sortedMap = djre.sortByFrequencyDescending();
			System.out.println ("\nTask 4 - Top 10 email addresses by frequency (descending):");
			int rank = 1;
			for (Entry<String, Integer> entry : sortedMap.entrySet()) {
				System.out.println (rank + ". " + entry.getKey() + " : " + entry.getValue());
				if (rank == 10) break;
				rank++;
			}

			// TASKS 3(b) & 4(b) Generate required output files
			djre.writeOutputFiles(sortedMap);

		} catch (Exception ex) {
			ex.printStackTrace ();
		}
	}
}