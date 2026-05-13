package com.game;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.Model;

public class HomePage extends WebPage {

    private String currentPlayer = "X";
    private String[] board = new String[9];
    private boolean gameOver = false;

    public HomePage() {

        setOutputMarkupId(true);

        Model<String> statusModel = Model.of("Turn: " + currentPlayer);

        Label status = new Label("status", statusModel);
        status.setOutputMarkupId(true);
        add(status);

        // Create 9 cells
        for (int i = 0; i < 9; i++) {

            final int index = i;

            Label textLabel = new Label("text" + i, Model.of(""));
            textLabel.setOutputMarkupId(true);

            AjaxLink<Void> cell = new AjaxLink<Void>("cell" + i) {

                @Override
                public void onClick(AjaxRequestTarget target) {

                    if (board[index] == null && !gameOver) {

                        board[index] = currentPlayer;

                        textLabel.setDefaultModelObject(currentPlayer);
                        target.add(textLabel);

                        if (checkWin(currentPlayer)) {

                            statusModel.setObject("Winner: " + currentPlayer);
                            gameOver = true;

                        } else if (isDraw()) {

                            statusModel.setObject("Draw!");
                            gameOver = true;

                        } else {

                            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
                            statusModel.setObject("Turn: " + currentPlayer);
                        }

                        target.add(status);
                    }
                }
            };

            cell.add(textLabel);

            add(cell);
        }

        // Reset button
        add(new AjaxLink<Void>("reset") {

            @Override
            public void onClick(AjaxRequestTarget target) {

                board = new String[9];
                currentPlayer = "X";
                gameOver = false;

                statusModel.setObject("Turn: " + currentPlayer);

                target.add(HomePage.this);
            }
        });
    }

    private boolean checkWin(String p) {

        int[][] win = {
                {0,1,2},
                {3,4,5},
                {6,7,8},

                {0,3,6},
                {1,4,7},
                {2,5,8},

                {0,4,8},
                {2,4,6}
        };

        for (int[] w : win) {

            if (p.equals(board[w[0]]) &&
                p.equals(board[w[1]]) &&
                p.equals(board[w[2]])) {

                return true;
            }
        }

        return false;
    }

    private boolean isDraw() {

        for (String s : board) {

            if (s == null) {
                return false;
            }
        }

        return true;
    }
}