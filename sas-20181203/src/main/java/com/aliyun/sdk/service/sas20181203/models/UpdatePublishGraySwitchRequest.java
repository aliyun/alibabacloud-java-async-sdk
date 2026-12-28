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
 * {@link UpdatePublishGraySwitchRequest} extends {@link RequestModel}
 *
 * <p>UpdatePublishGraySwitchRequest</p>
 */
public class UpdatePublishGraySwitchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GraySwitchStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer graySwitchStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private UpdatePublishGraySwitchRequest(Builder builder) {
        super(builder);
        this.graySwitchStatus = builder.graySwitchStatus;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePublishGraySwitchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return graySwitchStatus
     */
    public Integer getGraySwitchStatus() {
        return this.graySwitchStatus;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<UpdatePublishGraySwitchRequest, Builder> {
        private Integer graySwitchStatus; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePublishGraySwitchRequest request) {
            super(request);
            this.graySwitchStatus = request.graySwitchStatus;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>Specifies whether to enable the feature. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>0</strong>: Disabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder graySwitchStatus(Integer graySwitchStatus) {
            this.putQueryParameter("GraySwitchStatus", graySwitchStatus);
            this.graySwitchStatus = graySwitchStatus;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public UpdatePublishGraySwitchRequest build() {
            return new UpdatePublishGraySwitchRequest(this);
        } 

    } 

}
