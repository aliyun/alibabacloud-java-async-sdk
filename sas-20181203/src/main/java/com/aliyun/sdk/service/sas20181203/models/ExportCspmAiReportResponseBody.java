// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ExportCspmAiReportResponseBody} extends {@link TeaModel}
 *
 * <p>ExportCspmAiReportResponseBody</p>
 */
public class ExportCspmAiReportResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DownloadUrl")
    private String downloadUrl;

    @com.aliyun.core.annotation.NameInMap("ExportDate")
    private String exportDate;

    @com.aliyun.core.annotation.NameInMap("ExportId")
    private String exportId;

    @com.aliyun.core.annotation.NameInMap("ExportStatus")
    private String exportStatus;

    @com.aliyun.core.annotation.NameInMap("FileName")
    private String fileName;

    @com.aliyun.core.annotation.NameInMap("ReportId")
    private String reportId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UrlExpiredTime")
    private Long urlExpiredTime;

    private ExportCspmAiReportResponseBody(Builder builder) {
        this.downloadUrl = builder.downloadUrl;
        this.exportDate = builder.exportDate;
        this.exportId = builder.exportId;
        this.exportStatus = builder.exportStatus;
        this.fileName = builder.fileName;
        this.reportId = builder.reportId;
        this.requestId = builder.requestId;
        this.urlExpiredTime = builder.urlExpiredTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExportCspmAiReportResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return downloadUrl
     */
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    /**
     * @return exportDate
     */
    public String getExportDate() {
        return this.exportDate;
    }

    /**
     * @return exportId
     */
    public String getExportId() {
        return this.exportId;
    }

    /**
     * @return exportStatus
     */
    public String getExportStatus() {
        return this.exportStatus;
    }

    /**
     * @return fileName
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * @return reportId
     */
    public String getReportId() {
        return this.reportId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return urlExpiredTime
     */
    public Long getUrlExpiredTime() {
        return this.urlExpiredTime;
    }

    public static final class Builder {
        private String downloadUrl; 
        private String exportDate; 
        private String exportId; 
        private String exportStatus; 
        private String fileName; 
        private String reportId; 
        private String requestId; 
        private Long urlExpiredTime; 

        private Builder() {
        } 

        private Builder(ExportCspmAiReportResponseBody model) {
            this.downloadUrl = model.downloadUrl;
            this.exportDate = model.exportDate;
            this.exportId = model.exportId;
            this.exportStatus = model.exportStatus;
            this.fileName = model.fileName;
            this.reportId = model.reportId;
            this.requestId = model.requestId;
            this.urlExpiredTime = model.urlExpiredTime;
        } 

        /**
         * <p>The signed OSS download URL for the PDF file of the report. The URL points to the <code>cspm-ai-report/{aliUid}/{reportId}.pdf</code> object. The validity period is determined by the server configuration (for example, 3600 seconds). For the expiration time, see UrlExpiredTime. This parameter is an empty string if the export fails (ExportStatus=FAILED). If an unexpired export record is reused, the original URL is returned.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-ai-report/1234567890/e25d171bf21a487b819a96d607641e36.pdf?Expires=1779182000&OSSAccessKeyId=****&Signature=">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-ai-report/1234567890/e25d171bf21a487b819a96d607641e36.pdf?Expires=1779182000&amp;OSSAccessKeyId=****&amp;Signature=</a>****</p>
         */
        public Builder downloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }

        /**
         * <p>A reserved field. The server does not return this field in the current version. The value is always empty.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-19</p>
         */
        public Builder exportDate(String exportDate) {
            this.exportDate = exportDate;
            return this;
        }

        /**
         * <p>The ID of the export task, which is the unique identifier of the export record. The value is a 32-character hexadecimal string (a UUID without hyphens). You can use this ID to call GetCspmAiReportExportInfo to query the export status and download URL.</p>
         * 
         * <strong>example:</strong>
         * <p>a3f5c9d2e7b1486092d4f6a8c0e2b4d6</p>
         */
        public Builder exportId(String exportId) {
            this.exportId = exportId;
            return this;
        }

        /**
         * <p>The export status. Valid values:</p>
         * <ul>
         * <li><strong>PENDING</strong>: Pending. This is a reserved value and is not returned in the current version.</li>
         * <li><strong>PROCESSING</strong>: Processing. This is a reserved value and is not returned in the current version.</li>
         * <li><strong>SUCCESS</strong>: The export is successful and the report is available for download.</li>
         * <li><strong>FAILED</strong>: The export failed.
         * The current export process is synchronous. Only SUCCESS or FAILED is returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder exportStatus(String exportStatus) {
            this.exportStatus = exportStatus;
            return this;
        }

        /**
         * <p>The name of the exported file. This is a reserved field. The server does not return this field in the current version. The value is always empty. The actual name of the OSS object is <code>{reportId}.pdf</code>, which is reflected in the path of the DownloadUrl.</p>
         * 
         * <strong>example:</strong>
         * <p>e25d171bf21a487b819a96d607641e36.pdf</p>
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>The ID of the associated report. The value is the ReportId returned by SubmitCspmAiReport or included in the ListCspmAiReportHistory response. The value is a 32-character hexadecimal string, which is the ReportId of the echo request.</p>
         * 
         * <strong>example:</strong>
         * <p>e25d171bf21a487b819a96d607641e36</p>
         */
        public Builder reportId(String reportId) {
            this.reportId = reportId;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is a unique identifier generated by Alibaba Cloud for the request and can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>CB03A801-7A37-5686-8DC2-0B2A5E8B0011</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The expiration time of the download URL. The value is a UNIX timestamp in milliseconds. It is calculated by adding the validity period in seconds multiplied by 1000 to the time when the signature is generated. The validity period is determined by the server configuration (for example, 3600 seconds). After the URL expires, you can call ExportCspmAiReport again to generate a new signed URL based on the same OSS object.</p>
         * 
         * <strong>example:</strong>
         * <p>1779182000000</p>
         */
        public Builder urlExpiredTime(Long urlExpiredTime) {
            this.urlExpiredTime = urlExpiredTime;
            return this;
        }

        public ExportCspmAiReportResponseBody build() {
            return new ExportCspmAiReportResponseBody(this);
        } 

    } 

}
