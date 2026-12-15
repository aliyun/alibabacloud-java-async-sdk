// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link UpdateFindingsRequest} extends {@link RequestModel}
 *
 * <p>UpdateFindingsRequest</p>
 */
public class UpdateFindingsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FindingIds")
    private java.util.List<String> findingIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceArn")
    private String resourceArn;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    private UpdateFindingsRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.findingIds = builder.findingIds;
        this.resourceArn = builder.resourceArn;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateFindingsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzerName
     */
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    /**
     * @return findingIds
     */
    public java.util.List<String> getFindingIds() {
        return this.findingIds;
    }

    /**
     * @return resourceArn
     */
    public String getResourceArn() {
        return this.resourceArn;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<UpdateFindingsRequest, Builder> {
        private String analyzerName; 
        private java.util.List<String> findingIds; 
        private String resourceArn; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(UpdateFindingsRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.findingIds = request.findingIds;
            this.resourceArn = request.resourceArn;
            this.status = request.status;
        } 

        /**
         * <p>The analyzer name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MyAnalyzer</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putBodyParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        /**
         * <p>The list of finding IDs to update.</p>
         */
        public Builder findingIds(java.util.List<String> findingIds) {
            this.putBodyParameter("FindingIds", findingIds);
            this.findingIds = findingIds;
            return this;
        }

        /**
         * <p>Updates the status of all findings under the specified resource by resource ARN.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
         */
        public Builder resourceArn(String resourceArn) {
            this.putBodyParameter("ResourceArn", resourceArn);
            this.resourceArn = resourceArn;
            return this;
        }

        /**
         * <p>The target status to update to.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Archived</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public UpdateFindingsRequest build() {
            return new UpdateFindingsRequest(this);
        } 

    } 

}
