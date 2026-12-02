// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link UpdateCacheReserveRequest} extends {@link RequestModel}
 *
 * <p>UpdateCacheReserveRequest</p>
 */
public class UpdateCacheReserveRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CacheReserveInstanceId")
    private String cacheReserveInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Enable")
    private String enable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long siteId;

    private UpdateCacheReserveRequest(Builder builder) {
        super(builder);
        this.cacheReserveInstanceId = builder.cacheReserveInstanceId;
        this.enable = builder.enable;
        this.siteId = builder.siteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCacheReserveRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cacheReserveInstanceId
     */
    public String getCacheReserveInstanceId() {
        return this.cacheReserveInstanceId;
    }

    /**
     * @return enable
     */
    public String getEnable() {
        return this.enable;
    }

    /**
     * @return siteId
     */
    public Long getSiteId() {
        return this.siteId;
    }

    public static final class Builder extends Request.Builder<UpdateCacheReserveRequest, Builder> {
        private String cacheReserveInstanceId; 
        private String enable; 
        private Long siteId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCacheReserveRequest request) {
            super(request);
            this.cacheReserveInstanceId = request.cacheReserveInstanceId;
            this.enable = request.enable;
            this.siteId = request.siteId;
        } 

        /**
         * <p>The ID of the cache reserve instance. The value is the instance identity returned after you purchase the cache reserve feature.</p>
         * <blockquote>
         * <p>You must specify this parameter when Enable is set to on. If this parameter is not specified, the operation returns the InvalidParameter.Configs fault, which indicates a configuration parameter fault.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cr_hk_123456789</p>
         */
        public Builder cacheReserveInstanceId(String cacheReserveInstanceId) {
            this.putQueryParameter("CacheReserveInstanceId", cacheReserveInstanceId);
            this.cacheReserveInstanceId = cacheReserveInstanceId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the feature. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enables the feature.</li>
         * <li><strong>off</strong>: shutdown.</li>
         * </ul>
         * <blockquote>
         * <p>You must explicitly specify the Enable parameter when you invoke this operation. If this parameter is not specified, the operation returns the InvalidParameter.Configs fault, which indicates a configuration parameter fault. shutdown (off) also requires the site plan to support the cache reserve feature. If the plan does not support this feature, the operation returns the FunctionQuotaCheckFailed fault, which indicates that the current plan does not support the restricted function.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        public Builder enable(String enable) {
            this.putQueryParameter("Enable", enable);
            this.enable = enable;
            return this;
        }

        /**
         * <p>The ID of the site. You can call the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation to obtain the site ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456****</p>
         */
        public Builder siteId(Long siteId) {
            this.putQueryParameter("SiteId", siteId);
            this.siteId = siteId;
            return this;
        }

        @Override
        public UpdateCacheReserveRequest build() {
            return new UpdateCacheReserveRequest(this);
        } 

    } 

}
