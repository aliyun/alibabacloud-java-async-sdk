// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.promotion20161220.models;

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
 * {@link GetPromotionClickDetailResponseBody} extends {@link TeaModel}
 *
 * <p>GetPromotionClickDetailResponseBody</p>
 */
public class GetPromotionClickDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("clickKey")
    private Integer clickKey;

    @com.aliyun.core.annotation.NameInMap("clickType")
    private Integer clickType;

    @com.aliyun.core.annotation.NameInMap("clickUrl")
    private String clickUrl;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("eventName")
    private String eventName;

    @com.aliyun.core.annotation.NameInMap("id")
    private Integer id;

    @com.aliyun.core.annotation.NameInMap("media")
    private String media;

    @com.aliyun.core.annotation.NameInMap("mediaType")
    private String mediaType;

    @com.aliyun.core.annotation.NameInMap("msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("niche")
    private String niche;

    private GetPromotionClickDetailResponseBody(Builder builder) {
        this.clickKey = builder.clickKey;
        this.clickType = builder.clickType;
        this.clickUrl = builder.clickUrl;
        this.code = builder.code;
        this.eventName = builder.eventName;
        this.id = builder.id;
        this.media = builder.media;
        this.mediaType = builder.mediaType;
        this.msg = builder.msg;
        this.niche = builder.niche;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPromotionClickDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clickKey
     */
    public Integer getClickKey() {
        return this.clickKey;
    }

    /**
     * @return clickType
     */
    public Integer getClickType() {
        return this.clickType;
    }

    /**
     * @return clickUrl
     */
    public String getClickUrl() {
        return this.clickUrl;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return eventName
     */
    public String getEventName() {
        return this.eventName;
    }

    /**
     * @return id
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * @return media
     */
    public String getMedia() {
        return this.media;
    }

    /**
     * @return mediaType
     */
    public String getMediaType() {
        return this.mediaType;
    }

    /**
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return niche
     */
    public String getNiche() {
        return this.niche;
    }

    public static final class Builder {
        private Integer clickKey; 
        private Integer clickType; 
        private String clickUrl; 
        private String code; 
        private String eventName; 
        private Integer id; 
        private String media; 
        private String mediaType; 
        private String msg; 
        private String niche; 

        private Builder() {
        } 

        private Builder(GetPromotionClickDetailResponseBody model) {
            this.clickKey = model.clickKey;
            this.clickType = model.clickType;
            this.clickUrl = model.clickUrl;
            this.code = model.code;
            this.eventName = model.eventName;
            this.id = model.id;
            this.media = model.media;
            this.mediaType = model.mediaType;
            this.msg = model.msg;
            this.niche = model.niche;
        } 

        /**
         * clickKey.
         */
        public Builder clickKey(Integer clickKey) {
            this.clickKey = clickKey;
            return this;
        }

        /**
         * clickType.
         */
        public Builder clickType(Integer clickType) {
            this.clickType = clickType;
            return this;
        }

        /**
         * clickUrl.
         */
        public Builder clickUrl(String clickUrl) {
            this.clickUrl = clickUrl;
            return this;
        }

        /**
         * code.
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * eventName.
         */
        public Builder eventName(String eventName) {
            this.eventName = eventName;
            return this;
        }

        /**
         * id.
         */
        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        /**
         * media.
         */
        public Builder media(String media) {
            this.media = media;
            return this;
        }

        /**
         * mediaType.
         */
        public Builder mediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }

        /**
         * msg.
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * niche.
         */
        public Builder niche(String niche) {
            this.niche = niche;
            return this;
        }

        public GetPromotionClickDetailResponseBody build() {
            return new GetPromotionClickDetailResponseBody(this);
        } 

    } 

}
