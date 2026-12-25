// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DeleteResourceReportTaskRequest} extends {@link RequestModel}
 *
 * <p>DeleteResourceReportTaskRequest</p>
 */
public class DeleteResourceReportTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportTaskUuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String reportTaskUuid;

    private DeleteResourceReportTaskRequest(Builder builder) {
        super(builder);
        this.reportTaskUuid = builder.reportTaskUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteResourceReportTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return reportTaskUuid
     */
    public String getReportTaskUuid() {
        return this.reportTaskUuid;
    }

    public static final class Builder extends Request.Builder<DeleteResourceReportTaskRequest, Builder> {
        private String reportTaskUuid; 

        private Builder() {
            super();
        } 

        private Builder(DeleteResourceReportTaskRequest request) {
            super(request);
            this.reportTaskUuid = request.reportTaskUuid;
        } 

        /**
         * <p>The UUID of the resource report task to delete.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7b5f2c8e-3a91-4d62-8e17-2c6a40f9d3b5</p>
         */
        public Builder reportTaskUuid(String reportTaskUuid) {
            this.putQueryParameter("ReportTaskUuid", reportTaskUuid);
            this.reportTaskUuid = reportTaskUuid;
            return this;
        }

        @Override
        public DeleteResourceReportTaskRequest build() {
            return new DeleteResourceReportTaskRequest(this);
        } 

    } 

}
