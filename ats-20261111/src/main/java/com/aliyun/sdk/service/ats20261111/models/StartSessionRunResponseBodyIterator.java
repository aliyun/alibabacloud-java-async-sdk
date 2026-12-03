// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

import com.aliyun.core.utils.ParseUtil;
import darabonba.core.sse.SSEResponseIterator;
import darabonba.core.TeaModel;
import darabonba.core.utils.CommonUtil;

import java.util.*;

public class StartSessionRunResponseBodyIterator extends SSEResponseIterator<StartSessionRunResponseBody> {

    StartSessionRunResponseBodyIterator() {
    }

    public static StartSessionRunResponseBodyIterator create() {
        return new StartSessionRunResponseBodyIterator();
    }

    @Override
    protected StartSessionRunResponseBody toModel(String data) {
        StartSessionRunResponseBody result = StartSessionRunResponseBody.create();
        Map<String, Object> object = CommonUtil.assertAsMap(ParseUtil.parseJSON(data));
        TeaModel.toModel(object, result);
        return result;
    }

}
