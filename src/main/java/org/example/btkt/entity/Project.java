package org.example.btkt.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên dự án không được để trống")
    @Size(min = 5, max = 100, message = "độ dài ko hợp lệ")
    private String projectName;

    @NotBlank(message = "Khách hàng không được để trống")
    @Size(min = 2, max = 100, message = "độ dài ko hợp lệ")
    private String client;

    @NotNull(message = "Ngày bắt đầu không được để trống")
    @PastOrPresent(message = "Ngày bắt đầu phải là quá khứ hoặc hiện tại")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "Ngày kết thúc không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @NotNull(message = "Ngân sách không được để trống")
    @Min(value = 10000000, message = "Gía trị ko hợp lệ")
    @Max(value = 1000000000, message = "Gía trị ko hơpj lệ")
    private Double budget;

    @NotBlank(message = "Trạng thái không được để trống")
    @Pattern(regexp = "^(Mới|Đang thực hiện|Hoàn thành)$", message = "Trạng thái không hợp lệ")
    private String status;

    public Project() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}