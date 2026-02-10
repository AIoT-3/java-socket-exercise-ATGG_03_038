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
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 12345;
        final Scanner scanner = new Scanner(System.in);
        Socket socket = null;

        try {
            // TODO#1-1: 소켓을 생성하면서 서버에 연결하세요.
            socket = new Socket(host, port);
            // TODO#1-2: 소켓이 생성되면, 연결 정보를 출력합니다.
            // getInetAddress(), getPort()로 원격 서버 정보를 확인할 수 있습니다.
            System.out.printf("서버 연결 성공! 연결 정보: %s:%d%n",
                    socket.getInetAddress().getHostAddress(), socket.getPort());

            System.out.println("터미널을 열고, netstat를 이용해 소켓 연결 상태를 확인합니다.");
            System.out.println("엔터를 입력하시면 종료합니다.");
            scanner.nextLine();

        } catch (IOException e) {
            System.err.println("서버 연결 과정에서 오류가 발생하였습니다.");
        } finally {
            scanner.close();
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException ignore) {
                }
            }
        }
    }
}
