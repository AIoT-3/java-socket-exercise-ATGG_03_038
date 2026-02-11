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

package com.nhnacademy.client.main;

import lombok.extern.slf4j.Slf4j;

import java.io.*;

import com.nhnacademy.client.runnable.MessageClient;

@Slf4j
public class ClientMain {
    public static void main(String[] args) {
        // TODO#2-8 messageClient 객체를 생성하고, 스레드를 이용해 동작 시킵니다.
        MessageClient messageClient = new MessageClient();
        Thread thread = new Thread(messageClient);
        thread.start();

    }
}
