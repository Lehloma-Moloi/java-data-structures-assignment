/**
 * The GenericsKbArrayApp class provides a text-based interface for managing a knowledge base
 * using a traditional array. It supports loading, adding, and searching statements.
 */

import java.io.*;
import java.util.*;

/**
 * Constructs a new GenericsKbArrayApp.
 * Loads the knowledge base from a file.
 * Uses array to search and add/update terms.
 */
public class GenericsKbArrayApp
{
    public static void main(String[] args)
    {
        String[] terms = new String[100000];
        String[] sentences = new String[100000];
        double[] scores = new double[100000];
        String[] current_line;
        Scanner key = new Scanner(System.in);
        int answer;
        int size = 0;
        Scanner base;
        do
        {
            System.out.println("Choose an action from the menu:");
            System.out.println("1. Load a knowledge base from a file");
            System.out.println("2. Add a new statement to the knowledge base");
            System.out.println("3. Search for an item in the knowledge base by term");
            System.out.println("4. Search for an item in the knowledge base by term and sentence");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");
            answer = Integer.parseInt(key.nextLine());

            switch(answer)
            {
                case 1:
                    System.out.println("Enter file name: ");
                    size = 0;
                    try
                    {
                        base = new Scanner(new FileInputStream(key.nextLine()));
                        System.out.println("Knowledge base loaded successfully.");

                    }
                    catch (FileNotFoundException e)
                    {
                        System.out.println("File not found");
                        break;
                    }
                    while (base.hasNextLine())
                    {
                        current_line = base.nextLine().split("\t");////////////////
                        terms[size] = current_line[0];
                        sentences[size] = current_line[1];
                        scores[size] = Double.parseDouble(current_line[2]);
                        size++;
                    }
                    break;

                case 2:
                    if (size == 0)
                    {
                        System.out.println("Knowledge base not loaded. Please load knowledge base first before doing anything else");
                        System.out.println();
                        break;
                    }
                    System.out.print("Enter the term: ");
                    String term = key.nextLine();
                    System.out.print("Enter the statement: ");
                    String sentence = key.nextLine();
                    System.out.print("Enter the confidence score: ");
                    double score = Double.parseDouble(key.nextLine());
                    boolean found = false;

                    int index = 0;
                    for (int i = 0; i < size; i++)
                    {
                        if (term.equals(terms[i]))
                        {
                            found = true;
                            index = i;
                            break;
                        }
                    }

                    if ((found) && (score > scores[index]))
                    {
                        terms[index] = term;
                        sentences[index] = sentence;
                        scores[index] = score;
                        System.out.println(" Statement for term "+ term +" has been updated.");
                    }
                    else
                    {
                        System.out.println("Statement not found or current confidence score is higher, Please try again");
                    }
                    System.out.println();
                    break;

                case 3:
                    if (size == 0)
                    {
                        System.out.println("Knowledge base not loaded. Please load knowledge base first before doing anything else");
                        System.out.println();
                        break;

                    }
                    int index1 = 0;
                    boolean found1 = false;
                    System.out.print("Enter the term to search: ");
                    String term1 = key.nextLine();
                    System.out.println();
                    for (int i = 0; i < size; i++)
                    {
                        if (term1.equals(terms[i]))
                        {
                            found1 = true;
                            index1 = i;
                            break;
                        }
                    }

                    if (found1)
                    {
                        System.out.println("Statement found: " + sentences[index1] + " (Confidence score: " + scores[index1] + ")");
                        System.out.println();
                    }
                    else
                    {
                        System.out.println("Statement not found. Please try again");
                    }
                    break;

                case 4:
                    if (size == 0)
                    {
                        System.out.println("Knowledge base not loaded. Please load knowledge base first before doing anything else");
                        System.out.println();
                        break;

                    }
                    int index2 = 0;
                    boolean found2 = false;
                    System.out.print("Enter the term: ");
                    String term2 = key.nextLine();
                    System.out.print("Enter the statement to search for: ");
                    String sentence1 = key.nextLine();
                    System.out.println();
                    for (int i = 0; i < size; i++)
                    {
                        if (term2.equals(terms[i]) && (sentence1.equals(sentences[i])))
                        {
                            found2 = true;
                            index2 = i;
                            break;
                        }
                    }
                    if (found2)
                    {
                        System.out.println("The statement was found and has a confidence score of " + scores[index2]);
                    }
                    else
                    {
                        System.out.println("Statement not found. Please try again");
                    }
                    break;

                default:
                    System.out.println("Thank you and goodbye");
                    answer = 5;
            }

        } while (answer !=  5);
        System.exit(0);
    }

}
