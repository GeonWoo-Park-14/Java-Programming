import java.awt.Color;
import java.awt.Point;
import java.awt.Font;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.*;

public class BlockCreationAndDraggingFrame extends JFrame {
    private int blockCount = 0; //생성된 블록 번호 카운트(추가기능)

    public BlockCreationAndDraggingFrame() {
        super("블록 생성 및 드래깅 배치");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);

        setVisible(true);
        contentPane.setFocusable(true);
        contentPane.requestFocus();
    }

    class MyPanel extends JPanel {
        private MyMouse ml = new MyMouse();

        public MyPanel() {
            setLayout(null);

            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                	//if(e.getKeyChar() != 'm')  return; // m이 아닌 다른 키가 눌러진 경우
                    int keyCode = e.getKeyCode();

                    // 추가기능 1 : 'c' 또는 'C' 키를 누르면 모든 블록 초기화
                    if (keyCode == KeyEvent.VK_C) {
                        MyPanel.this.removeAll();
                        blockCount = 0;
                        MyPanel.this.repaint();
                        return;
                    } 
                    //기존 기능 강화 : m 하고 M 되도록.
                    if (keyCode != KeyEvent.VK_M) {
                        return;
                    }
                    
                    blockCount++;
                    //라벨 la를 생성한다.
                    JLabel la = new JLabel(String.valueOf(blockCount), SwingConstants.CENTER); 
                    la.setFont(new Font("맑은 고딕", Font.BOLD, 16));
                    la.setForeground(Color.WHITE);

                    la.setSize(80, 80); // 라벨 la 크기를 (80, 80)으로 설정한다.
                    la.setLocation(100, 100); // 라벨 la 생성 위치를 (100, 100)으로 설정한다.
                    la.setOpaque(true); // 라벨 la을 불투명하게 한다.

                    int r = (int) (Math.random() * 256); 
                    int g = (int) (Math.random() * 256); 
                    int b = (int) (Math.random() * 256); 
                    la.setBackground(new Color(r, g, b)); 

                    la.addMouseListener(ml); // 라벨 la에 마우스 리스너를 달아야 한다.
                    la.addMouseMotionListener(ml); //라벨 la에 모션 리스너를 달아야 한다.

                    MyPanel.this.add(la); // 현재 패널에 레이블 부착
                    MyPanel.this.setComponentZOrder(la, 0); // 새 블록이 가장 위에 보이도록 설정
                    MyPanel.this.repaint(); // 패널 다시 그리기
                }
            });
        }

        class MyMouse extends MouseAdapter { // 마우스 리스너
            private Point pressedP = null;

            @Override
            public void mousePressed(MouseEvent e) {
                JLabel la = (JLabel) e.getSource();

                //추가 기능 2 : 마우스 우클릭 시 해당 블록 삭제
                if (SwingUtilities.isRightMouseButton(e)) {
                    MyPanel.this.remove(la);
                    MyPanel.this.repaint();
                    
                    return;
                }

                // 추가 기능 3: 더블 클릭 시 블록 색상 랜덤 변경
                if (e.getClickCount() == 2) {
                    int r = (int) (Math.random() * 256);
                    int g = (int) (Math.random() * 256);
                    int b = (int) (Math.random() * 256);
                    la.setBackground(new Color(r, g, b));
                }

                pressedP = e.getPoint(); // 마우스가 눌러진 위치 저장

                // 추가 기능 4 : 선택한 블록을 맨 앞으로 가져오고 테두리 강조
                MyPanel.this.setComponentZOrder(la, 0);
                la.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
                MyPanel.this.repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (pressedP == null) {
                	return;
                }

                Point draggedP = e.getPoint();
                int distX = draggedP.x - pressedP.x; // 마우스 드래그된 거리 x
                int distY = draggedP.y - pressedP.y; // 마우스 드래그된 거리 y

                JLabel la = (JLabel) e.getSource(); // 마우스가 드래그된 JLabel 컴포넌트
                la.setLocation(la.getX() + distX, la.getY() + distY); // 마우스가 드래그되는 거리만큼 la 이동
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                JLabel la = (JLabel) e.getSource();
                la.setBorder(null); // 드래그 종료 시 테두리 해제
                pressedP = null;
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
    
}