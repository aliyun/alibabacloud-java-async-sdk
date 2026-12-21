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
 * {@link GetCheckAiAnalysisRequest} extends {@link RequestModel}
 *
 * <p>GetCheckAiAnalysisRequest</p>
 */
public class GetCheckAiAnalysisRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckId")
    private Long checkId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Types")
    private java.util.List<String> types;

    private GetCheckAiAnalysisRequest(Builder builder) {
        super(builder);
        this.checkId = builder.checkId;
        this.types = builder.types;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCheckAiAnalysisRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkId
     */
    public Long getCheckId() {
        return this.checkId;
    }

    /**
     * @return types
     */
    public java.util.List<String> getTypes() {
        return this.types;
    }

    public static final class Builder extends Request.Builder<GetCheckAiAnalysisRequest, Builder> {
        private Long checkId; 
        private java.util.List<String> types; 

        private Builder() {
            super();
        } 

        private Builder(GetCheckAiAnalysisRequest request) {
            super(request);
            this.checkId = request.checkId;
            this.types = request.types;
        } 

        /**
         * <p>The ID of the check item.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCheckItemWarningSummary~~">ListCheckItemWarningSummary</a> operation to obtain this parameter. This parameter is not required when Types includes only recommendation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>76</p>
         */
        public Builder checkId(Long checkId) {
            this.putQueryParameter("CheckId", checkId);
            this.checkId = checkId;
            return this;
        }

        /**
         * <p>The list of analysis types. If this parameter is not specified or is left empty, all types are returned.</p>
         */
        public Builder types(java.util.List<String> types) {
            this.putQueryParameter("Types", types);
            this.types = types;
            return this;
        }

        @Override
        public GetCheckAiAnalysisRequest build() {
            return new GetCheckAiAnalysisRequest(this);
        } 

    } 

}
