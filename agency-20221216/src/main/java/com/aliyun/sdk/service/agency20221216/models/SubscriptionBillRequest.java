// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20221216.models;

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
 * {@link SubscriptionBillRequest} extends {@link RequestModel}
 *
 * <p>SubscriptionBillRequest</p>
 */
public class SubscriptionBillRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginBillingCycle")
    @com.aliyun.core.annotation.Validation(required = true)
    private String beginBillingCycle;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BillFormat")
    @com.aliyun.core.annotation.Validation(required = true)
    private String billFormat;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketOwnerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bucketOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubscribeBucket")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subscribeBucket;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubscribeSegmentSize")
    private Integer subscribeSegmentSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubscribeType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subscribeType;

    private SubscriptionBillRequest(Builder builder) {
        super(builder);
        this.beginBillingCycle = builder.beginBillingCycle;
        this.billFormat = builder.billFormat;
        this.bucketOwnerId = builder.bucketOwnerId;
        this.subscribeBucket = builder.subscribeBucket;
        this.subscribeSegmentSize = builder.subscribeSegmentSize;
        this.subscribeType = builder.subscribeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubscriptionBillRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return beginBillingCycle
     */
    public String getBeginBillingCycle() {
        return this.beginBillingCycle;
    }

    /**
     * @return billFormat
     */
    public String getBillFormat() {
        return this.billFormat;
    }

    /**
     * @return bucketOwnerId
     */
    public Long getBucketOwnerId() {
        return this.bucketOwnerId;
    }

    /**
     * @return subscribeBucket
     */
    public String getSubscribeBucket() {
        return this.subscribeBucket;
    }

    /**
     * @return subscribeSegmentSize
     */
    public Integer getSubscribeSegmentSize() {
        return this.subscribeSegmentSize;
    }

    /**
     * @return subscribeType
     */
    public String getSubscribeType() {
        return this.subscribeType;
    }

    public static final class Builder extends Request.Builder<SubscriptionBillRequest, Builder> {
        private String beginBillingCycle; 
        private String billFormat; 
        private Long bucketOwnerId; 
        private String subscribeBucket; 
        private Integer subscribeSegmentSize; 
        private String subscribeType; 

        private Builder() {
            super();
        } 

        private Builder(SubscriptionBillRequest request) {
            super(request);
            this.beginBillingCycle = request.beginBillingCycle;
            this.billFormat = request.billFormat;
            this.bucketOwnerId = request.bucketOwnerId;
            this.subscribeBucket = request.subscribeBucket;
            this.subscribeSegmentSize = request.subscribeSegmentSize;
            this.subscribeType = request.subscribeType;
        } 

        /**
         * <p>The starting month for pushing bills.
         * Format: yyyy-MM.</p>
         * <p>After the subscription succeeds, the system automatically pushes the data from the starting billing cycle to the current time. A maximum of six months of recent data (including the current month) can be pushed. If the period exceeds six months, the subscription is invalid.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-10</p>
         */
        public Builder beginBillingCycle(String beginBillingCycle) {
            this.putQueryParameter("BeginBillingCycle", beginBillingCycle);
            this.beginBillingCycle = beginBillingCycle;
            return this;
        }

        /**
         * <p>The format of the bill file. Valid values:</p>
         * <ul>
         * <li>csv</li>
         * <li>parquet</li>
         * </ul>
         * <p>If you subscribe to multiple file types, use different buckets for the subscriptions to prevent files from being overwritten.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>csv</p>
         */
        public Builder billFormat(String billFormat) {
            this.putQueryParameter("BillFormat", billFormat);
            this.billFormat = billFormat;
            return this;
        }

        /**
         * <p>The UID of the account to which the OSS bucket for storing the files belongs.</p>
         * <p>If the subscription is made by a partner and the files need to be pushed to the OSS bucket of a subordinate partner account, this account must be the subordinate partner account of the partner account, and the <a href="https://ram.console.aliyun.com/?spm=api-workbench.API%20Document.0.0.68c71e0fhmTSJp#/role/authorize?request=%7B%22Requests%22:%20%7B%22request1%22:%20%7B%22RoleName%22:%20%22AliyunConsumeDump2OSSRole%22,%20%22TemplateId%22:%20%22Dump2OSSRole%22%7D%7D,%20%22ReturnUrl%22:%20%22https:%2F%2Fusercenter2.aliyun.com%22,%20%22Service%22:%20%22Consume%22%7D">AliyunConsumeDump2OSSRole</a> permission must be granted to the subordinate partner account. </p>
         * <p>If the subscription is made by a partner and the files are pushed to the OSS bucket of the partner account, the <a href="https://ram.console.aliyun.com/?spm=api-workbench.API%20Document.0.0.68c71e0fhmTSJp#/role/authorize?request=%7B%22Requests%22:%20%7B%22request1%22:%20%7B%22RoleName%22:%20%22AliyunConsumeDump2OSSRole%22,%20%22TemplateId%22:%20%22Dump2OSSRole%22%7D%7D,%20%22ReturnUrl%22:%20%22https:%2F%2Fusercenter2.aliyun.com%22,%20%22Service%22:%20%22Consume%22%7D">AliyunConsumeDump2OSSRole</a> permission must be granted to the partner account.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5569414254138836</p>
         */
        public Builder bucketOwnerId(Long bucketOwnerId) {
            this.putQueryParameter("BucketOwnerId", bucketOwnerId);
            this.bucketOwnerId = bucketOwnerId;
            return this;
        }

        /**
         * <p>The name of the OSS bucket that stores the bills.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bill-bucket</p>
         */
        public Builder subscribeBucket(String subscribeBucket) {
            this.putQueryParameter("SubscribeBucket", subscribeBucket);
            this.subscribeBucket = subscribeBucket;
            return this;
        }

        /**
         * <p>The threshold for the number of bill data rows in a single file. If the number of rows exceeds this threshold, the data is automatically split into multiple files. The naming convention for the split files is <code>uid_billType_billCycle_SquenceNo_fileNo</code>.</p>
         * <p>If the file names are identical except for the fileNo parameter, the files are considered to be of the same billing cycle and the same type, and are multiple files generated due to splitting.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        public Builder subscribeSegmentSize(Integer subscribeSegmentSize) {
            this.putQueryParameter("SubscribeSegmentSize", subscribeSegmentSize);
            this.subscribeSegmentSize = subscribeSegmentSize;
            return this;
        }

        /**
         * <p>The subscription type. Valid values: </p>
         * <ul>
         * <li>EndUserInstanceDaily: customer instance daily bill.</li>
         * <li>EndUserlnstanceMonthly: customer instance monthly bill.</li>
         * <li>PartnerInstanceDaily: partner instance daily bill.</li>
         * <li>PartnerInstanceMonthly: partner instance monthly bill.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PartnerInstanceMonthly</p>
         */
        public Builder subscribeType(String subscribeType) {
            this.putQueryParameter("SubscribeType", subscribeType);
            this.subscribeType = subscribeType;
            return this;
        }

        @Override
        public SubscriptionBillRequest build() {
            return new SubscriptionBillRequest(this);
        } 

    } 

}
