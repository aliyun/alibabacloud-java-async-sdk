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
 * {@link GetFunctionTrialStatusRequest} extends {@link RequestModel}
 *
 * <p>GetFunctionTrialStatusRequest</p>
 */
public class GetFunctionTrialStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FunctionName")
    private String functionName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private GetFunctionTrialStatusRequest(Builder builder) {
        super(builder);
        this.functionName = builder.functionName;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFunctionTrialStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return functionName
     */
    public String getFunctionName() {
        return this.functionName;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<GetFunctionTrialStatusRequest, Builder> {
        private String functionName; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(GetFunctionTrialStatusRequest request) {
            super(request);
            this.functionName = request.functionName;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The name of the feature module. Valid values:</p>
         * <ul>
         * <li>trail_file_detect_api_reward: file detection API trial</li>
         * <li>trail_honeypot_reward: honeypot trial</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required. If it is not provided, the API returns an HTTP 400 error with the error code -101.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>trail_file_detect_api_reward</p>
         */
        public Builder functionName(String functionName) {
            this.putQueryParameter("FunctionName", functionName);
            this.functionName = functionName;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public GetFunctionTrialStatusRequest build() {
            return new GetFunctionTrialStatusRequest(this);
        } 

    } 

}
