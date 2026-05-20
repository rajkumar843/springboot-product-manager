package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="prod_tab")
public class Product {
	@Id
	@GeneratedValue
	@Column(name="p_id")
	private Integer prodId;
	@Column(name="p_code")
	private String prodCode;
	@Column(name="p_cost")
	private Double prodCost;
	@Column(name="p_vendor")
	private String prodVendor;
	@Column(name="p_gst")
	private Double prodGst;
	@Column(name="p_prodDis")
	private Double prodDis;

}
