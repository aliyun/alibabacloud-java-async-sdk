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
 * {@link ModifyConcernNecessityRequest} extends {@link RequestModel}
 *
 * <p>ModifyConcernNecessityRequest</p>
 */
public class ModifyConcernNecessityRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConcernNecessity")
    private String concernNecessity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private String resourceDirectoryAccountId;

    private ModifyConcernNecessityRequest(Builder builder) {
        super(builder);
        this.concernNecessity = builder.concernNecessity;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyConcernNecessityRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return concernNecessity
     */
    public String getConcernNecessity() {
        return this.concernNecessity;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<ModifyConcernNecessityRequest, Builder> {
        private String concernNecessity; 
        private String resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyConcernNecessityRequest request) {
            super(request);
            this.concernNecessity = request.concernNecessity;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The list of vulnerability priorities. Valid values:</p>
         * <ul>
         * <li>asap: High.</li>
         * <li>later: Medium.</li>
         * <li>nntf: Low.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>asap,nntf</p>
         */
        public Builder concernNecessity(String concernNecessity) {
            this.putQueryParameter("ConcernNecessity", concernNecessity);
            this.concernNecessity = concernNecessity;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(String resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public ModifyConcernNecessityRequest build() {
            return new ModifyConcernNecessityRequest(this);
        } 

    } 

}
