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
 * {@link GetModuleConfigStatusRequest} extends {@link RequestModel}
 *
 * <p>GetModuleConfigStatusRequest</p>
 */
public class GetModuleConfigStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModuleNames")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> moduleNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private GetModuleConfigStatusRequest(Builder builder) {
        super(builder);
        this.moduleNames = builder.moduleNames;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetModuleConfigStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return moduleNames
     */
    public java.util.List<String> getModuleNames() {
        return this.moduleNames;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<GetModuleConfigStatusRequest, Builder> {
        private java.util.List<String> moduleNames; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(GetModuleConfigStatusRequest request) {
            super(request);
            this.moduleNames = request.moduleNames;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The list of product modules to query.</p>
         * <p>This parameter is required.</p>
         */
        public Builder moduleNames(java.util.List<String> moduleNames) {
            String moduleNamesShrink = shrink(moduleNames, "ModuleNames", "json");
            this.putQueryParameter("ModuleNames", moduleNamesShrink);
            this.moduleNames = moduleNames;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
        public GetModuleConfigStatusRequest build() {
            return new GetModuleConfigStatusRequest(this);
        } 

    } 

}
