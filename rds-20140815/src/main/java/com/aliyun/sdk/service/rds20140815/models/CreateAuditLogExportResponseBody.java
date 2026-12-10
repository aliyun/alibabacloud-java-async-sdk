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
 * {@link CreateAuditLogExportResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAuditLogExportResponseBody</p>
 */
public class CreateAuditLogExportResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExportId")
    private String exportId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private CreateAuditLogExportResponseBody(Builder builder) {
        this.exportId = builder.exportId;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAuditLogExportResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return exportId
     */
    public String getExportId() {
        return this.exportId;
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
        private String exportId; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(CreateAuditLogExportResponseBody model) {
            this.exportId = model.exportId;
            this.requestId = model.requestId;
            this.status = model.status;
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
         * <p>The status of the task. After creation, the status is typically PENDING.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public CreateAuditLogExportResponseBody build() {
            return new CreateAuditLogExportResponseBody(this);
        } 

    } 

}
