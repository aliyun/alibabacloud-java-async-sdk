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
 * {@link DeleteImageRequest} extends {@link RequestModel}
 *
 * <p>DeleteImageRequest</p>
 */
public class DeleteImageRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Filter")
    private String filter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IsDeleteByFilter")
    private Boolean isDeleteByFilter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PicName")
    private String picName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductId")
    private String productId;

    private DeleteImageRequest(Builder builder) {
        super(builder);
        this.filter = builder.filter;
        this.instanceName = builder.instanceName;
        this.isDeleteByFilter = builder.isDeleteByFilter;
        this.picName = builder.picName;
        this.productId = builder.productId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteImageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return isDeleteByFilter
     */
    public Boolean getIsDeleteByFilter() {
        return this.isDeleteByFilter;
    }

    /**
     * @return picName
     */
    public String getPicName() {
        return this.picName;
    }

    /**
     * @return productId
     */
    public String getProductId() {
        return this.productId;
    }

    public static final class Builder extends Request.Builder<DeleteImageRequest, Builder> {
        private String filter; 
        private String instanceName; 
        private Boolean isDeleteByFilter; 
        private String picName; 
        private String productId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteImageRequest request) {
            super(request);
            this.filter = request.filter;
            this.instanceName = request.instanceName;
            this.isDeleteByFilter = request.isDeleteByFilter;
            this.picName = request.picName;
            this.productId = request.productId;
        } 

        /**
         * <p>The filter condition. The supported operators for int_attr are greater than (&gt;), greater than or equal to (&gt;=), less than (&lt;), less than or equal to (&lt;=), and equal to (=). The supported operators for str_attr are equal to (=) and not equal to (!=). You can use AND and OR to connect multiple conditions.
         * Examples:</p>
         * <ul>
         * <li>int_attr &gt;= 100.</li>
         * <li>str_attr != &quot;value1&quot;.</li>
         * <li>int_attr = 1000 AND str_attr = &quot;value1&quot;.<blockquote>
         * <p>The filter condition can be up to 4,096 characters in length.</p>
         * </blockquote>
         * </li>
         * </ul>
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
         * <p>The name of the Image Search instance. The name can be up to 20 characters in length.
         * If you have already purchased an Image Search instance, you can log on to the <a href="https://imagesearch.console.aliyun.com/">Image Search console</a> to view the instance name.
         * If you have not purchased an Image Search instance, refer to <a href="https://help.aliyun.com/document_detail/179178.html">Activate the service</a> and <a href="https://help.aliyun.com/document_detail/66569.html">Create an instance</a>.</p>
         * <blockquote>
         * <p>The instance name is not the instance ID. The instance name must be unique within a region. Make sure to distinguish between them when you use them.</p>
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
         * <p>Specifies whether to delete images based on the Filter field.</p>
         * <blockquote>
         * <ol>
         * <li>If this parameter is set to true, images are deleted based on Filter or Filter and ProductId, and Filter is required. 2. If this parameter is set to false, images are deleted based on ProductId or ProductId and PicName, and ProductId is required.</li>
         * </ol>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isDeleteByFilter(Boolean isDeleteByFilter) {
            this.putBodyParameter("IsDeleteByFilter", isDeleteByFilter);
            this.isDeleteByFilter = isDeleteByFilter;
            return this;
        }

        /**
         * <p>The image name.</p>
         * <ul>
         * <li>If you do not specify this parameter, all images under the specified ProductId are deleted.</li>
         * <li>If you specify this parameter, the image specified by ProductId and PicName is deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2092061_1.jpg</p>
         */
        public Builder picName(String picName) {
            this.putBodyParameter("PicName", picName);
            this.picName = picName;
            return this;
        }

        /**
         * <p>The product ID.</p>
         * <blockquote>
         * <ol>
         * <li>A product can have multiple images. 2. If the IsDeleteByFilter field is set to false, this field is required.</li>
         * </ol>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2092061_1</p>
         */
        public Builder productId(String productId) {
            this.putBodyParameter("ProductId", productId);
            this.productId = productId;
            return this;
        }

        @Override
        public DeleteImageRequest build() {
            return new DeleteImageRequest(this);
        } 

    } 

}
