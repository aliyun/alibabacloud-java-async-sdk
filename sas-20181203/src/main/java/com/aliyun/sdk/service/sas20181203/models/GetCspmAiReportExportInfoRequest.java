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
 * {@link GetCspmAiReportExportInfoRequest} extends {@link RequestModel}
 *
 * <p>GetCspmAiReportExportInfoRequest</p>
 */
public class GetCspmAiReportExportInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExportId")
    private String exportId;

    private GetCspmAiReportExportInfoRequest(Builder builder) {
        super(builder);
        this.exportId = builder.exportId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCspmAiReportExportInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return exportId
     */
    public String getExportId() {
        return this.exportId;
    }

    public static final class Builder extends Request.Builder<GetCspmAiReportExportInfoRequest, Builder> {
        private String exportId; 

        private Builder() {
            super();
        } 

        private Builder(GetCspmAiReportExportInfoRequest request) {
            super(request);
            this.exportId = request.exportId;
        } 

        /**
         * <p>The ID of the export task. Obtain the value from the ExportId parameter returned by the ExportCspmAiReport operation. The value is a 32-character hexadecimal string. This parameter is required. If the value is empty, does not exist, or does not belong to the current account, the InvalidParam error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>a3f5c9d2e7b1486092d4f6a8c0e2b4d6</p>
         */
        public Builder exportId(String exportId) {
            this.putQueryParameter("ExportId", exportId);
            this.exportId = exportId;
            return this;
        }

        @Override
        public GetCspmAiReportExportInfoRequest build() {
            return new GetCspmAiReportExportInfoRequest(this);
        } 

    } 

}
