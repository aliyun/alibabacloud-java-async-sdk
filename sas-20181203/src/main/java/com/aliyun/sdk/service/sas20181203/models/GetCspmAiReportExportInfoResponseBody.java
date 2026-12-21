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
 * {@link GetCspmAiReportExportInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetCspmAiReportExportInfoResponseBody</p>
 */
public class GetCspmAiReportExportInfoResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ReportId")
    private String reportId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UrlExpiredTime")
    private Long urlExpiredTime;

    private GetCspmAiReportExportInfoResponseBody(Builder builder) {
        this.downloadUrl = builder.downloadUrl;
        this.exportDate = builder.exportDate;
        this.exportId = builder.exportId;
        this.exportStatus = builder.exportStatus;
        this.fileName = builder.fileName;
        this.message = builder.message;
        this.reportId = builder.reportId;
        this.requestId = builder.requestId;
        this.urlExpiredTime = builder.urlExpiredTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCspmAiReportExportInfoResponseBody create() {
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
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String message; 
        private String reportId; 
        private String requestId; 
        private Long urlExpiredTime; 

        private Builder() {
        } 

        private Builder(GetCspmAiReportExportInfoResponseBody model) {
            this.downloadUrl = model.downloadUrl;
            this.exportDate = model.exportDate;
            this.exportId = model.exportId;
            this.exportStatus = model.exportStatus;
            this.fileName = model.fileName;
            this.message = model.message;
            this.reportId = model.reportId;
            this.requestId = model.requestId;
            this.urlExpiredTime = model.urlExpiredTime;
        } 

        /**
         * <p>The signed OSS download URL of the report PDF file. This is the value saved in the export record and points to the cspm-ai-report/{aliUid}/{reportId}.pdf object. This parameter is available when ExportStatus is set to SUCCESS. If the export fails, an empty string is returned. This operation does not regenerate the URL. If the URL expires, you must call ExportCspmAiReport again.</p>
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
         * <p>The ID of the export task. The value is a 32-character hexadecimal string and echoes the ExportId in the request.</p>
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
         * <li><strong>SUCCESS</strong>: The export succeeded and the report is available for download.</li>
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
         * <p>The name of the exported file. This is a reserved field. The server does not return this field in the current version. The value is always empty. The actual name of the OSS object is {reportId}.pdf, which is not returned in this field.</p>
         * 
         * <strong>example:</strong>
         * <p>e25d171bf21a487b819a96d607641e36.pdf</p>
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>The prompt message. This is a reserved field. The server does not return this field in the current version. The value is always empty. If a call fails, the error message is located in the top-level Message parameter of the response, not in this field.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-message</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the associated report. The value is a 32-character hexadecimal string and is the same as the ReportId parameter returned by the SubmitCspmAiReport operation or included in the ListCspmAiReportHistory response.</p>
         * 
         * <strong>example:</strong>
         * <p>e25d171bf21a487b819a96d607641e36</p>
         */
        public Builder reportId(String reportId) {
            this.reportId = reportId;
            return this;
        }

        /**
         * <p><strong>The request ID.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>CB03A801-7A37-5686-8DC2-0B2A5E8B0011</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The expiration time of the download URL. The value is a UNIX timestamp in milliseconds. This corresponds to the url_expire_time field in the export record, which is calculated by adding the validity period in seconds multiplied by 1,000 to the time when the signature is generated. For example, the validity period can be configured as 3,600 seconds. If the URL expires, you must call ExportCspmAiReport again to refresh the download URL.</p>
         * 
         * <strong>example:</strong>
         * <p>1779182000000</p>
         */
        public Builder urlExpiredTime(Long urlExpiredTime) {
            this.urlExpiredTime = urlExpiredTime;
            return this;
        }

        public GetCspmAiReportExportInfoResponseBody build() {
            return new GetCspmAiReportExportInfoResponseBody(this);
        } 

    } 

}
