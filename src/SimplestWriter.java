import components.simplewriter.SimpleWriter;

/**
 * {@code SimplestWriterKernel} enhanced with secondary methods.
 */

public interface SimplestWriter extends SimplestWriterKernel {
    /**
     * Creates a paragraph on the HTML file that out is writing to.
     *
     * @param out
     *            The output stream
     * @param p
     *            the string that is to be used as the content of the paragraph
     * @updates out.content
     * @requires out.is_open
     * @ensures out.content = #out.content * [p]
     */
    private static void createParagraph(SimpleWriter out, String p) {
        assert out != null : "Violation of: out is not null";
        assert out.isOpen() : "Violation of: out.is_open";

        out.println("<p>" + p + "</p>");
    }

    /**
     * Adds an image to the HTML file that out is writing to.
     *
     * @param out
     *            the output stream
     *
     * @param imgFile
     *            the file for the source of the image
     *
     * @param description
     *            the description of the image
     *
     * @updates out.content
     * @requires out.is_open
     * @ensures out.content = #out.content *[the image 'imgFile' and it's
     *          description 'description']
     */
    private static void addImage(SimpleWriter out, String imgFile,
            String description) {
        assert out != null : "Violation of: out is not null";
        assert out.isOpen() : "Violation of: out.is_open";

        out.println("<img src= " + imgFile + " alt= " + description + ">");
    }

}
