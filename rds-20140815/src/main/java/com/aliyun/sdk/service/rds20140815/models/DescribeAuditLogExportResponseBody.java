// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeAuditLogExportResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAuditLogExportResponseBody</p>
 */
public class DescribeAuditLogExportResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DownloadUrl")
    private String downloadUrl;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("ExpireTime")
    private String expireTime;

    @com.aliyun.core.annotation.NameInMap("ExportId")
    private String exportId;

    @com.aliyun.core.annotation.NameInMap("ExportedRows")
    private Long exportedRows;

    @com.aliyun.core.annotation.NameInMap("FileName")
    private String fileName;

    @com.aliyun.core.annotation.NameInMap("FileSize")
    private Long fileSize;

    @com.aliyun.core.annotation.NameInMap("Progress")
    private Integer progress;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private DescribeAuditLogExportResponseBody(Builder builder) {
        this.downloadUrl = builder.downloadUrl;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.expireTime = builder.expireTime;
        this.exportId = builder.exportId;
        this.exportedRows = builder.exportedRows;
        this.fileName = builder.fileName;
        this.fileSize = builder.fileSize;
        this.progress = builder.progress;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditLogExportResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return expireTime
     */
    public String getExpireTime() {
        return this.expireTime;
    }

    /**
     * @return exportId
     */
    public String getExportId() {
        return this.exportId;
    }

    /**
     * @return exportedRows
     */
    public Long getExportedRows() {
        return this.exportedRows;
    }

    /**
     * @return fileName
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * @return fileSize
     */
    public Long getFileSize() {
        return this.fileSize;
    }

    /**
     * @return progress
     */
    public Integer getProgress() {
        return this.progress;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String downloadUrl; 
        private String errorCode; 
        private String errorMessage; 
        private String expireTime; 
        private String exportId; 
        private Long exportedRows; 
        private String fileName; 
        private Long fileSize; 
        private Integer progress; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(DescribeAuditLogExportResponseBody model) {
            this.downloadUrl = model.downloadUrl;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.expireTime = model.expireTime;
            this.exportId = model.exportId;
            this.exportedRows = model.exportedRows;
            this.fileName = model.fileName;
            this.fileSize = model.fileSize;
            this.progress = model.progress;
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * <p>The short-lived signed OSS download URL.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder downloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }

        /**
         * <p>The error code returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The expiration time of the exported file.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder expireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }

        /**
         * <p>The ID of the export task.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder exportId(String exportId) {
            this.exportId = exportId;
            return this;
        }

        /**
         * <p>The number of exported records.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder exportedRows(Long exportedRows) {
            this.exportedRows = exportedRows;
            return this;
        }

        /**
         * <p>The name of the exported file.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>The size of the exported file. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        /**
         * <p>The progress of the task. Valid values: 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DescribeAuditLogExportResponseBody build() {
            return new DescribeAuditLogExportResponseBody(this);
        } 

    } 

}
