/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy;

import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Echo Server
 *
 */
public class ReconnectableServer {
    public static void echoHandler(Socket socket) {
        // TODO#1-1: 인수의 유효성의 검사합니다. 유효하지 않을 경우, IllegalArgumentException()을 발생시킵니다.
        if (socket == null) {
            throw new IllegalArgumentException("Socket cannot be null");
        }
        /*
         * TOOD#1-2: 소켓에서 데이터 송수신을 위한 I/O Stream을 가져와 관련 객체를 생성하고,
         * 클라이언트와 데이터를 주고 받습니다.
         */
        try (Scanner socketIn = new Scanner(socket.getInputStream());
             PrintStream socketOut = new PrintStream(socket.getOutputStream())) {

            // 클라이언트가 연결되어 있는 동안 계속 대화
            while (!Thread.currentThread().isInterrupted()) {
                // 클라이언트의 메시지 대기 (여기서 멈춤)
                String line = socketIn.nextLine();

                if (line.isEmpty()) {
                    break; // 빈 줄이면 대화 종료
                }

                System.out.println("메시지 수신: " + line);

                // 에코(반사) 전송
                socketOut.println(line);
            }

        } catch (NoSuchElementException e) {
            System.out.println("클라이언트가 연결을 끊었습니다. (대기 상태로 돌아갑니다)");
        } catch (IOException e) {
            System.err.println("데이터 통신 중 오류 발생: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        int port = 12345;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("소켓을 생성하였습니다.");
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("클라이언트 연결을 기다립니다.");
                /*
                 * TODO#1-3: 클라이언트 접속을 기다리며, 접속하여 생성되는 소켓으로 메시지를 주고 받습니다.
                 * 연결이 끊어지면, 다시 접속을 기다립니다.
                 */
                try (Socket socket = serverSocket.accept()) {
                    System.out.printf("클라이언트 접속함: %s (Port: %d)%n",
                            socket.getInetAddress().getHostAddress(), socket.getPort());

                    // 여기서 대화 시작 (이 함수가 끝나야만 다음 줄로 넘어감 = 한 번에 한 명만 가능)
                    echoHandler(socket);

                } catch (IOException e) {
                    System.err.println("클라이언트 연결 수락 중 오류: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("연결에 오류가 발생하였습니다: " + e.getMessage());
        }
    }
}
