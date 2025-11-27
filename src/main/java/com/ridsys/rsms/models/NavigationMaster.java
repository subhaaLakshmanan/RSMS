package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@NamedNativeQuery(name = "NavigationMaster.getAllNavigationMasters", query = "select id,navigation_name as navigationName,nick_name as nickName,isactive from navigation_master where isactive=1", resultSetMapping = "Mapping.GetNavigationList")
@NamedNativeQuery(name = "NavigationMaster.getNotAvailableNavigationListByNaviationList", query = "select nm.id,nm.navigation_name as navigationName,nick_name as nickName,isactive from navigation_master nm left join (select id from navigation_master where find_in_set(id,:navigationlist)) as excluded on excluded.id=nm.id where isactive=1 and excluded.id is null order by nm.navigation_name", resultSetMapping = "Mapping.GetNavigationList")
@NamedNativeQuery(name = "NavigationMaster.getAvailableNaviationByNavigationList", query = "select id,navigation_name as navigationName,nick_name as nickName,isactive from navigation_master where isactive=1 and id in :navigationlist", resultSetMapping = "Mapping.GetNavigationList")
@NamedNativeQuery(name = "NavigationMaster.getAvailableNavigationNamesByNavigationList", query = "SELECT id,navigation_name AS navigationName,nick_name AS nickName, CASE  WHEN id IN :navigationlist THEN 1  ELSE 0 END AS isactive FROM navigation_master WHERE isactive = 1", resultSetMapping = "Mapping.GetNavigationList")

@SqlResultSetMapping(name = "Mapping.GetNavigationList", classes = {
		@ConstructorResult(targetClass = NavigationMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "navigationName", type = String.class),
				@ColumnResult(name = "nickName", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class)

		}) })



@Entity
@Data
@Table(name = "navigation_master",uniqueConstraints = @UniqueConstraint(columnNames = "navigation_name"))
public class NavigationMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "navigation_name", nullable = false, unique = true)
	private String navigationName;

	@Column(name = "created_date", nullable = false)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "isactive", nullable = false)
	private boolean isactive;

	@Column(name = "nick_name")
	private String nickName;

	public NavigationMaster(int id, String navigationName,  String nickName,boolean isactive) {
		super();
		this.id = id;
		this.navigationName = navigationName;
		this.isactive = isactive;
		this.nickName = nickName;
	}
	
	
}
