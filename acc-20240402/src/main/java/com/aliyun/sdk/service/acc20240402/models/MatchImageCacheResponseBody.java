// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.acc20240402.models;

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
 * {@link MatchImageCacheResponseBody} extends {@link TeaModel}
 *
 * <p>MatchImageCacheResponseBody</p>
 */
public class MatchImageCacheResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Image")
    private String image;

    @com.aliyun.core.annotation.NameInMap("ImageCacheId")
    private String imageCacheId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Size")
    private Integer size;

    private MatchImageCacheResponseBody(Builder builder) {
        this.image = builder.image;
        this.imageCacheId = builder.imageCacheId;
        this.requestId = builder.requestId;
        this.size = builder.size;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MatchImageCacheResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return image
     */
    public String getImage() {
        return this.image;
    }

    /**
     * @return imageCacheId
     */
    public String getImageCacheId() {
        return this.imageCacheId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return size
     */
    public Integer getSize() {
        return this.size;
    }

    public static final class Builder {
        private String image; 
        private String imageCacheId; 
        private String requestId; 
        private Integer size; 

        private Builder() {
        } 

        private Builder(MatchImageCacheResponseBody model) {
            this.image = model.image;
            this.imageCacheId = model.imageCacheId;
            this.requestId = model.requestId;
            this.size = model.size;
        } 

        /**
         * <p>The name of the container image in the matched image cache.</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>The ID of the matched image cache.</p>
         * 
         * <strong>example:</strong>
         * <p>imc-bp1dj*****</p>
         */
        public Builder imageCacheId(String imageCacheId) {
            this.imageCacheId = imageCacheId;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0E234675-3465-4CC3-9D0F-9A864BC*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The size of the matched image cache. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder size(Integer size) {
            this.size = size;
            return this;
        }

        public MatchImageCacheResponseBody build() {
            return new MatchImageCacheResponseBody(this);
        } 

    } 

}
