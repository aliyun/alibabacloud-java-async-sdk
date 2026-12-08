// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link GetExportTransferFileRecordsResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetExportTransferFileRecordsResultResponseBody</p>
 */
public class GetExportTransferFileRecordsResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IsCompleted")
    private Boolean isCompleted;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Url")
    private String url;

    private GetExportTransferFileRecordsResultResponseBody(Builder builder) {
        this.isCompleted = builder.isCompleted;
        this.requestId = builder.requestId;
        this.url = builder.url;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetExportTransferFileRecordsResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return isCompleted
     */
    public Boolean getIsCompleted() {
        return this.isCompleted;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    public static final class Builder {
        private Boolean isCompleted; 
        private String requestId; 
        private String url; 

        private Builder() {
        } 

        private Builder(GetExportTransferFileRecordsResultResponseBody model) {
            this.isCompleted = model.isCompleted;
            this.requestId = model.requestId;
            this.url = model.url;
        } 

        /**
         * <p>Indicates whether the export task is complete.</p>
         */
        public Builder isCompleted(Boolean isCompleted) {
            this.isCompleted = isCompleted;
            return this;
        }

        /**
         * <p>The unique identifier of the API request.</p>
         * 
         * <strong>example:</strong>
         * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The URL of the exported result file.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-shanghai.aliyuncs.com/export_folder//export-transferfile-auditlogs.csv">https://example-bucket.oss-cn-shanghai.aliyuncs.com/export_folder//export-transferfile-auditlogs.csv</a></p>
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        public GetExportTransferFileRecordsResultResponseBody build() {
            return new GetExportTransferFileRecordsResultResponseBody(this);
        } 

    } 

}
