/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;

/**
 *
 * @author facundo
 */
public interface SerializableCSV {
        String toCSV();
        SerializableCSV fromCSV(String linea);
}
