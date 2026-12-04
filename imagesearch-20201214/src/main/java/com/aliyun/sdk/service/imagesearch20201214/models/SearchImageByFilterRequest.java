// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imagesearch20201214.models;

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
 * {@link SearchImageByFilterRequest} extends {@link RequestModel}
 *
 * <p>SearchImageByFilterRequest</p>
 */
public class SearchImageByFilterRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Filter")
    @com.aliyun.core.annotation.Validation(required = true)
    private String filter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Num")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer num;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Start")
    @com.aliyun.core.annotation.Validation(maximum = 499)
    private Integer start;

    private SearchImageByFilterRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.filter = builder.filter;
        this.instanceName = builder.instanceName;
        this.num = builder.num;
        this.start = builder.start;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SearchImageByFilterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return filter
     */
    public String getFilter() {
        return this.filter;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return num
     */
    public Integer getNum() {
        return this.num;
    }

    /**
     * @return start
     */
    public Integer getStart() {
        return this.start;
    }

    public static final class Builder extends Request.Builder<SearchImageByFilterRequest, Builder> {
        private String regionId; 
        private String filter; 
        private String instanceName; 
        private Integer num; 
        private Integer start; 

        private Builder() {
            super();
        } 

        private Builder(SearchImageByFilterRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.filter = request.filter;
            this.instanceName = request.instanceName;
            this.num = request.num;
            this.start = request.start;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The filter conditions. The supported operators for int_attr are in, not in, greater than (&gt;), greater than or equal to (&gt;=), less than (&lt;), less than or equal to (&lt;=), and equal to (=). The supported operators for str_attr are in, not in, equal to (=), and not equal to (!=). You can use AND and OR to connect multiple conditions. Examples:</p>
         * <ul>
         * <li>int_attr &gt;= 100.</li>
         * <li>str_attr != &quot;value1&quot;.</li>
         * <li>int_attr = 1000 AND str_attr = &quot;value1&quot;.</li>
         * </ul>
         * <blockquote>
         * <p>The filter conditions can be up to 4,096 characters in length.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>int_attr=1000 AND str_attr=&quot;value1&quot;</p>
         */
        public Builder filter(String filter) {
            this.putBodyParameter("Filter", filter);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The name of the Image Search instance. The name can be up to 20 characters in length. If you have purchased an Image Search instance, you can log on to the <a href="https://imagesearch.console.aliyun.com/">Image Search console</a> to view the instance name. If you have not purchased an Image Search instance, refer to <a href="https://help.aliyun.com/document_detail/179178.html">Activate the service</a> and <a href="https://help.aliyun.com/document_detail/66569.html">Create an instance</a>.</p>
         * <blockquote>
         * <p>The instance name is not the instance ID. Make sure to distinguish between them.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demoinstance1</p>
         */
        public Builder instanceName(String instanceName) {
            this.putBodyParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The number of results to return. Valid values: 1 to 100. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder num(Integer num) {
            this.putBodyParameter("Num", num);
            this.num = num;
            return this;
        }

        /**
         * <p>The starting position of the results to return. Valid values: 0 to 499. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder start(Integer start) {
            this.putBodyParameter("Start", start);
            this.start = start;
            return this;
        }

        @Override
        public SearchImageByFilterRequest build() {
            return new SearchImageByFilterRequest(this);
        } 

    } 

}
