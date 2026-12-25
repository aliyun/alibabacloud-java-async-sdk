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
 * {@link ListPrivateRegistryListRequest} extends {@link RequestModel}
 *
 * <p>ListPrivateRegistryListRequest</p>
 */
public class ListPrivateRegistryListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistryType")
    private String registryType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private ListPrivateRegistryListRequest(Builder builder) {
        super(builder);
        this.registryType = builder.registryType;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPrivateRegistryListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return registryType
     */
    public String getRegistryType() {
        return this.registryType;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<ListPrivateRegistryListRequest, Builder> {
        private String registryType; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(ListPrivateRegistryListRequest request) {
            super(request);
            this.registryType = request.registryType;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The type of the image repository. Valid values:</p>
         * <ul>
         * <li><p><strong>acr</strong>: ACR</p>
         * </li>
         * <li><p><strong>harbor</strong>: Harbor</p>
         * </li>
         * <li><p><strong>quay</strong>: Quay</p>
         * </li>
         * <li><p><strong>CI/CD</strong>: Jenkins</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>harbor</p>
         */
        public Builder registryType(String registryType) {
            this.putQueryParameter("RegistryType", registryType);
            this.registryType = registryType;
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
        public ListPrivateRegistryListRequest build() {
            return new ListPrivateRegistryListRequest(this);
        } 

    } 

}
