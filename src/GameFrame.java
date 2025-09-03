import java.awt.*;



public class GameFrame {


    protected BoardPanel panel;

    int righe;
    int colonne;
    int size;
    int ShapeHeight;
    int ShapeWidth;
    public boolean[][] matrice;
    public boolean disegna=true;


    public GameFrame(BoardPanel panel, boolean[][] matrice) {
        setBoardPanel(panel);
        this.righe = panel.getRows();
        this.colonne = panel.getColumns();
        this.matrice = matrice;


    }
    /**
     * Gets the graphics panel.
     *
     * @return the panel
     */
    public BoardPanel getBoardPanel() {
        return panel;
    }


    /**
     * Sets the graphics panel.
     *
     * @param panel
     *           the graphics panel for the fractals
     */

    public void setBoardPanel(BoardPanel panel) {
        this.panel = panel;
    }








    //builds a graphic dark gray frame
    public void Cornice() {
        for (int i=0; i<righe;i++) {
            for(int j=0; j<colonne; j++) {
                if(i==righe-1 || j==0 || j==colonne-1) {
                    panel.drawRectangle(i, j, Color.DARK_GRAY);

                }
            }
        }

    }

    //builds a cheesboard pattern
    public void scacchiera() {

        for (int i = 0; i < righe; i++) {
            for (int j = 0; j < colonne; j++) {
                if ((i + j) % 2 == 0) {
                    panel.drawRectangle(i, j, Color.LIGHT_GRAY);
                }
            }
        }

    }


    public void setMatrice(boolean[][]matrix)
    {
        matrice=matrix;
    }
}


//tetrisgame ---> GameFrame
//aprireanimationboardframe ---> TetrisGame

