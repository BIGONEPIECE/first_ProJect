package com.iopakage;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class IOFileStreamTransform {
    public static void main(String[] args) throws IOException {
//        DataOutputStream dos = new DataOutputStream(new FileOutputStream("data.bin"));
//            dos.writeInt(2026);
//            dos.writeUTF("Hello 世界");
//            dos.writeDouble(3.14);
//        try (ObjectOutputStream oos = new ObjectOutputStream(
//                new FileOutputStream("user.obj"))) {
//            oos.writeObject(new User("Alice", "123456!", LocalDate.now()));
//        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write("临时数据".getBytes(StandardCharsets.UTF_8));
        byte[] bytes = baos.toByteArray(); // 转为字节数组供后续使用
        System.out.println(new String(bytes, StandardCharsets.UTF_8));
        System.out.println(bytes.length);
        for (byte b : bytes) {
            System.out.println(b);
        }
        baos.close();
    }
}
