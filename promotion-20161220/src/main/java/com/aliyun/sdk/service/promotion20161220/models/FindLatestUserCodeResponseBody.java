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
 * {@link FindLatestUserCodeResponseBody} extends {@link TeaModel}
 *
 * <p>FindLatestUserCodeResponseBody</p>
 */
public class FindLatestUserCodeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("msg")
    private String msg;

    private FindLatestUserCodeResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.msg = builder.msg;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FindLatestUserCodeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String msg; 

        private Builder() {
        } 

        private Builder(FindLatestUserCodeResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.msg = model.msg;
        } 

        /**
         * code.
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * msg.
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        public FindLatestUserCodeResponseBody build() {
            return new FindLatestUserCodeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link FindLatestUserCodeResponseBody} extends {@link TeaModel}
     *
     * <p>FindLatestUserCodeResponseBody</p>
     */
    public static class PromotionCode extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("activityCode")
        private String activityCode;

        @com.aliyun.core.annotation.NameInMap("effectiveTime")
        private String effectiveTime;

        @com.aliyun.core.annotation.NameInMap("expireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("id")
        private Integer id;

        @com.aliyun.core.annotation.NameInMap("niche")
        private Integer niche;

        @com.aliyun.core.annotation.NameInMap("ownerHid")
        private Long ownerHid;

        @com.aliyun.core.annotation.NameInMap("ownerId")
        private Long ownerId;

        @com.aliyun.core.annotation.NameInMap("promotionCode")
        private String promotionCode;

        @com.aliyun.core.annotation.NameInMap("restrictAllUser")
        private Integer restrictAllUser;

        @com.aliyun.core.annotation.NameInMap("restrictSingleUser")
        private Integer restrictSingleUser;

        @com.aliyun.core.annotation.NameInMap("suitableCrow")
        private Integer suitableCrow;

        private PromotionCode(Builder builder) {
            this.activityCode = builder.activityCode;
            this.effectiveTime = builder.effectiveTime;
            this.expireTime = builder.expireTime;
            this.id = builder.id;
            this.niche = builder.niche;
            this.ownerHid = builder.ownerHid;
            this.ownerId = builder.ownerId;
            this.promotionCode = builder.promotionCode;
            this.restrictAllUser = builder.restrictAllUser;
            this.restrictSingleUser = builder.restrictSingleUser;
            this.suitableCrow = builder.suitableCrow;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PromotionCode create() {
            return builder().build();
        }

        /**
         * @return activityCode
         */
        public String getActivityCode() {
            return this.activityCode;
        }

        /**
         * @return effectiveTime
         */
        public String getEffectiveTime() {
            return this.effectiveTime;
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return id
         */
        public Integer getId() {
            return this.id;
        }

        /**
         * @return niche
         */
        public Integer getNiche() {
            return this.niche;
        }

        /**
         * @return ownerHid
         */
        public Long getOwnerHid() {
            return this.ownerHid;
        }

        /**
         * @return ownerId
         */
        public Long getOwnerId() {
            return this.ownerId;
        }

        /**
         * @return promotionCode
         */
        public String getPromotionCode() {
            return this.promotionCode;
        }

        /**
         * @return restrictAllUser
         */
        public Integer getRestrictAllUser() {
            return this.restrictAllUser;
        }

        /**
         * @return restrictSingleUser
         */
        public Integer getRestrictSingleUser() {
            return this.restrictSingleUser;
        }

        /**
         * @return suitableCrow
         */
        public Integer getSuitableCrow() {
            return this.suitableCrow;
        }

        public static final class Builder {
            private String activityCode; 
            private String effectiveTime; 
            private String expireTime; 
            private Integer id; 
            private Integer niche; 
            private Long ownerHid; 
            private Long ownerId; 
            private String promotionCode; 
            private Integer restrictAllUser; 
            private Integer restrictSingleUser; 
            private Integer suitableCrow; 

            private Builder() {
            } 

            private Builder(PromotionCode model) {
                this.activityCode = model.activityCode;
                this.effectiveTime = model.effectiveTime;
                this.expireTime = model.expireTime;
                this.id = model.id;
                this.niche = model.niche;
                this.ownerHid = model.ownerHid;
                this.ownerId = model.ownerId;
                this.promotionCode = model.promotionCode;
                this.restrictAllUser = model.restrictAllUser;
                this.restrictSingleUser = model.restrictSingleUser;
                this.suitableCrow = model.suitableCrow;
            } 

            /**
             * activityCode.
             */
            public Builder activityCode(String activityCode) {
                this.activityCode = activityCode;
                return this;
            }

            /**
             * effectiveTime.
             */
            public Builder effectiveTime(String effectiveTime) {
                this.effectiveTime = effectiveTime;
                return this;
            }

            /**
             * expireTime.
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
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
             * niche.
             */
            public Builder niche(Integer niche) {
                this.niche = niche;
                return this;
            }

            /**
             * ownerHid.
             */
            public Builder ownerHid(Long ownerHid) {
                this.ownerHid = ownerHid;
                return this;
            }

            /**
             * ownerId.
             */
            public Builder ownerId(Long ownerId) {
                this.ownerId = ownerId;
                return this;
            }

            /**
             * promotionCode.
             */
            public Builder promotionCode(String promotionCode) {
                this.promotionCode = promotionCode;
                return this;
            }

            /**
             * restrictAllUser.
             */
            public Builder restrictAllUser(Integer restrictAllUser) {
                this.restrictAllUser = restrictAllUser;
                return this;
            }

            /**
             * restrictSingleUser.
             */
            public Builder restrictSingleUser(Integer restrictSingleUser) {
                this.restrictSingleUser = restrictSingleUser;
                return this;
            }

            /**
             * suitableCrow.
             */
            public Builder suitableCrow(Integer suitableCrow) {
                this.suitableCrow = suitableCrow;
                return this;
            }

            public PromotionCode build() {
                return new PromotionCode(this);
            } 

        } 

    }
    /**
     * 
     * {@link FindLatestUserCodeResponseBody} extends {@link TeaModel}
     *
     * <p>FindLatestUserCodeResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PromotionCode")
        private java.util.List<PromotionCode> promotionCode;

        private Data(Builder builder) {
            this.promotionCode = builder.promotionCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return promotionCode
         */
        public java.util.List<PromotionCode> getPromotionCode() {
            return this.promotionCode;
        }

        public static final class Builder {
            private java.util.List<PromotionCode> promotionCode; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.promotionCode = model.promotionCode;
            } 

            /**
             * PromotionCode.
             */
            public Builder promotionCode(java.util.List<PromotionCode> promotionCode) {
                this.promotionCode = promotionCode;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
