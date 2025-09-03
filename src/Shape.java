import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;


public class Shape {

    public Shape(int tipo, Point position, boolean[][]matrice, int rotazione) {

        this.tipo = tipo;
        this.position=position;
        this.matrice=matrice;
        this.CreateShape();
        while(rotazione>0) {
            rotazione--;
            rotate();

        }

    }

    private void updateShape(Point point)
    {
        int x = point.x; //offset di traslazione di x
        int y = point.y; //offset di traslazione di y
        for(int i=0;i<blocchi.size();i++) {
            blocchi.get(i).x += x; //ogni blocco si muove di x
            blocchi.get(i).y += y;

        }

    }

    public void DrawTo(BoardPanel panel) {
        for(int i=0;i<blocchi.size();i++) {
            panel.drawRectangle(blocchi.get(i).x, blocchi.get(i).y, color);
            matrice[blocchi.get(i).x][blocchi.get(i).y]=true;

        }
    }



    public void setPosition(Point point) {
        Point PrevPos = this.position;

        this.position=point;

        this.updateShape(new Point (position.x - PrevPos.x, position.y - PrevPos.y));
    }

    public void CreateShape() {
        int x = position.x;
        int y = position.y;

        switch (tipo) {
            case 1: //J SHAPE
                color=Color.BLUE;

                blocchi.add(new Point(x,y));
                blocchi.add(new Point(x,y+2));
                blocchi.add(new Point(x, y+1));
                blocchi.add(new Point(x+1, y+2));
                ;
                break;
            case 2: //L SHAPE
                color=Color.ORANGE;

                blocchi.add(new Point(x,y));
                blocchi.add(new Point(x+1,y));
                blocchi.add(new Point(x, y+1));
                blocchi.add(new Point(x, y+2));
                ;
                break;
            case 3: //O SHAPE
                color=Color.YELLOW;

                blocchi.add(new Point(x,y));
                blocchi.add(new Point(x+1,y+1));
                blocchi.add(new Point(x, y+1));
                blocchi.add(new Point(x+1, y));
                ;
                break;
            case 4: //S SHAPE
                color=Color.GREEN;

                blocchi.add(new Point(x+1,y));
                blocchi.add(new Point(x+1,y+1));
                blocchi.add(new Point(x, y+1));
                blocchi.add(new Point(x+1, y+2));
                ;
                break;
            case 5:  //T SHAPE
                color=Color.MAGENTA;

                blocchi.add(new Point(x,y));
                blocchi.add(new Point(x,y+1));
                blocchi.add(new Point(x, y+2));
                blocchi.add(new Point(x+1, y+1));
                ;
                break;
            case 6:  //Z SHAPE
                color=Color.RED;

                blocchi.add(new Point(x,y));
                blocchi.add(new Point(x,y+1));
                blocchi.add(new Point(x+1, y+1));
                blocchi.add(new Point(x+1, y+2));

                break;
            case 7: //I SHAPE
                color=Color.CYAN;
                blocchi.add(new Point(x,y)) ;

                blocchi.add(new Point(x+1,y));
                blocchi.add(new Point(x+2,y));
                blocchi.add(new Point(x+3,y));
                ;
                break;
        }
    }

    // a method to rotate clockwise a tetrimino
    public void rotate() {

        int width=getShapeWidth();
        int height = getShapeHeight();
        //must find the center block which is going to be the center of the rotation
        int y=blocchi.get(0).y;
        int x=blocchi.get(0).x;
        for(int i=0;i<blocchi.size();i++) {
            if(blocchi.get(i).y<y) { //controlliamo l'ascissa di ogni punto
                y=blocchi.get(i).y;

            }
            if(blocchi.get(i).x<x) {
                x=blocchi.get(i).x;
            }

        }
        x+=(int)(width/2);  //the center has this coordinates
        y+=(int)(height/2);

        //moving the tetrimino at the origin
//	 for(int i=0;i<blocchi.size();i++) {
//		 blocchi.set(i, new Point (blocchi.get(i).x-x, blocchi.get(i).y-y));
//	}

        for (Point blocco : blocchi) {
            blocco.x -= x;
            blocco.y -= y;
        }

        //rotating
//	 for(int i=0;i<blocchi.size();i++) {
//		 blocchi.set(i, new Point (blocchi.get(i).y, -blocchi.get(i).x)); //(x,y)>>>(y,-x) to rotate
//
//	}
        for (Point blocco : blocchi) {
            int temp = blocco.x;
            blocco.x = blocco.y;
            blocco.y = -temp;
        }

        //moving back the tetrimino
//	 for(int i=0;i<blocchi.size();i++) {
//		 blocchi.set(i, new Point (blocchi.get(i).x+x, blocchi.get(i).y+y));
//	}
//
        for (Point blocco : blocchi) {
            blocco.x += x;
            blocco.y += y;
        }


    }

    //gets the top-left block of the rectangle containing the tetrimino. This position might not be part of the shape
    public Point getPosition() {

        int y=blocchi.get(0).y;
        int x=blocchi.get(0).x;
        for(int i=0;i<blocchi.size();i++) {
            if(blocchi.get(i).y<y) { //controlliamo l'ascissa di ogni punto
                y=blocchi.get(i).y;

            }
            if(blocchi.get(i).x<x) {
                x=blocchi.get(i).x;
            }

        }
        Point pos = new Point(x,y);


        return pos;
    }

    public void BlackRow(BoardPanel panel) {

        for(int i=0;i<IndDaElim.size();i++) {
            panel.drawRectangle(IndDaElim.get(i).x, IndDaElim.get(i).y, Color.BLACK);

        }
    }


    public void RemoveBlocks() {

        this.blocchi.removeAll(IndDaElim);


        IndDaElim.clear();
    }

    //will be used to reset the matrix
    public void UpdateMatrice() {

        for(int i=0;i<blocchi.size();i++) {

            matrice[blocchi.get(i).x][blocchi.get(i).y]=true;


        }

    }



    public int getShapeHeight() {
        int y = blocchi.get(0).x;
        int x = blocchi.get(0).x;

        for (Point blocco : blocchi) {
            if (blocco.x < y) {
                y = blocco.x;
            }
            if (blocco.x > x) {
                x = blocco.x;
            }
        }

        return (x - y) + 1;
    }



    public int getShapeWidth() {
        int y=blocchi.get(0).y;
        int x=blocchi.get(0).y;
        for(int i=0;i<blocchi.size();i++) {
            if(blocchi.get(i).y<y) { //controlliamo l'ordinata di ogni punto
                y=blocchi.get(i).y;
            }
            if(blocchi.get(i).y>x) {
                x=blocchi.get(i).y;
            }
        }
        return (x-y)+1;
    }

    private int tipo; //determinates the shape
    private Point position; //
    protected List<Point> blocchi = new ArrayList<Point>(); //creating a new array of 4 dimension (4 blocks)
    private Color color;
    private boolean [][] matrice;
    protected List<Point> IndDaElim = new ArrayList<Point>();



}

